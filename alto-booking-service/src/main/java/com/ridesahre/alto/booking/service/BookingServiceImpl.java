package com.ridesahre.alto.booking.service;

import com.ridesahre.alto.booking.client.PaymentServiceClient;
import com.ridesahre.alto.booking.client.PricingServiceClient;
import com.ridesahre.alto.booking.dto.*;
import com.ridesahre.alto.booking.entity.BookingEntity;
import com.ridesahre.alto.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingServiceImpl implements BookingService {
    private final BookingRepository repository;
    private final PricingServiceClient pricingClient;
    private final PaymentServiceClient paymentClient;

    public BookingServiceImpl(BookingRepository repository,
            PricingServiceClient pricingClient,
            PaymentServiceClient paymentClient) {
        this.repository = repository;
        this.pricingClient = pricingClient;
        this.paymentClient = paymentClient;
    }

    @Override
    @Transactional
    public BookingResponse create(BookingRequest request) {
        if (!request.dropoffTime().isAfter(request.pickupTime())) {
            throw new IllegalArgumentException("Drop-off time must be after pick-up time");
        }

        // If pricing is unavailable, the pricing client's circuit breaker opens and this fails safely.
        FareResponse fare = pricingClient.calculateFare(
                new FareRequest(request.baseFare(), request.ridePeriod()));

        BookingEntity booking = repository.save(new BookingEntity(
                request.riderId(), request.pickupLocation(), request.dropoffLocation(),
                request.pickupTime(), request.dropoffTime(), request.baseFare(),
                request.ridePeriod(), fare.finalFare()));

        try {
            PaymentResponse payment = paymentClient.makePayment(new PaymentRequest(
                    booking.getId(), request.riderId(), fare.finalFare(), "USD"));
            if (payment == null || !"APPROVED".equals(payment.status())) {
                booking.paymentFailed();
            } else {
                booking.confirm(payment.paymentId());
            }
        } catch (RuntimeException paymentFailure) {
            // Booking is retained for reconciliation; it is not marked as paid.
            booking.paymentFailed();
        }

        return map(repository.save(booking));
    }

    @Override
    @Transactional(readOnly = true)
    public BookingResponse get(Long id) {
        return map(repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + id)));
    }

    private BookingResponse map(BookingEntity booking) {
        return new BookingResponse(booking.getId(), booking.getRiderId(),
                booking.getPickupLocation(), booking.getDropoffLocation(),
                booking.getPickupTime(), booking.getDropoffTime(), booking.getBaseFare(),
                booking.getRidePeriod(), booking.getFinalFare(), booking.getStatus(),
                booking.getPaymentId());
    }
}
