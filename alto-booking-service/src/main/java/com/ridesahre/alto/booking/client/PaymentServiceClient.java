package com.ridesahre.alto.booking.client;

import com.ridesahre.alto.booking.dto.PaymentRequest;
import com.ridesahre.alto.booking.dto.PaymentResponse;
import com.ridesahre.alto.booking.exception.ServiceCommunicationException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PaymentServiceClient {
    private final RestClient restClient;
    private final String paymentUrl;

    public PaymentServiceClient(RestClient altoRestClient,
            @Value("${alto.services.payment-url}") String paymentUrl) {
        this.restClient = altoRestClient;
        this.paymentUrl = paymentUrl;
    }

    // Intentionally no automatic Retry: payment operations must be idempotent before retrying.
    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public PaymentResponse makePayment(PaymentRequest request) {
        return restClient.post()
                .uri(paymentUrl + "/api/payments")
                .body(request)
                .retrieve()
                .body(PaymentResponse.class);
    }

    private PaymentResponse paymentFallback(PaymentRequest request, Throwable cause) {
        throw new ServiceCommunicationException(
                "Payment service is temporarily unavailable; payment was not confirmed", cause);
    }
}
