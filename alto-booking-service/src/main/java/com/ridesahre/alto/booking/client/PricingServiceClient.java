package com.ridesahre.alto.booking.client;

import com.ridesahre.alto.booking.dto.FareRequest;
import com.ridesahre.alto.booking.dto.FareResponse;
import com.ridesahre.alto.booking.exception.ServiceCommunicationException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PricingServiceClient {
    private final RestClient restClient;
    private final String pricingUrl;

    public PricingServiceClient(RestClient altoRestClient,
            @Value("${alto.services.pricing-url}") String pricingUrl) {
        this.restClient = altoRestClient;
        this.pricingUrl = pricingUrl;
    }

    @Retry(name = "pricingRetry")
    @CircuitBreaker(name = "pricingService", fallbackMethod = "pricingFallback")
    public FareResponse calculateFare(FareRequest request) {
        FareResponse response = restClient.post()
                .uri(pricingUrl + "/api/rides/pricing/calculate")
                .body(request)
                .retrieve()
                .body(FareResponse.class);
        if (response == null) {
            throw new ServiceCommunicationException("Pricing service returned an empty response");
        }
        return response;
    }

    private FareResponse pricingFallback(FareRequest request, Throwable cause) {
        throw new ServiceCommunicationException(
                "Pricing service is temporarily unavailable; fare could not be calculated", cause);
    }
}
