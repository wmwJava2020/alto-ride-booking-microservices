package com.ridesahre.alto.booking.dto;
import com.ridesahre.alto.booking.model.BookingStatus;
import com.ridesahre.alto.booking.model.RidePeriod;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record BookingResponse(Long bookingId,Long riderId,String pickupLocation,String dropoffLocation,
 LocalDateTime pickupTime,LocalDateTime dropoffTime,BigDecimal baseFare,RidePeriod ridePeriod,
 BigDecimal finalFare,BookingStatus status,Long paymentId) {}
