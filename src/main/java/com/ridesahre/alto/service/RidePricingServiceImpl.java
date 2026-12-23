package com.ridesahre.alto.service;

import com.ridesahre.alto.customer.RideRateRequest;
import com.ridesahre.alto.customer.RideRateResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Author: Wondafrash
 * Date: 12/19/2026
 * Time: 4:16 PM
 */

@Component
public class RidePricingServiceImpl implements RidePricingService {

    @Override
    public RideRateResponse calculateFare(RideRateRequest request) {

        // Get base fare
        BigDecimal baseFare = request.baseFare();

        // Get multiplier from enum
        BigDecimal rate = request.ridePeriod().getRate();

        // Calculate final fare
        BigDecimal finalFare = baseFare
                .multiply(rate)
                .setScale(2, RoundingMode.HALF_UP);

        // Return response
        return new RideRateResponse(
                baseFare,
                request.ridePeriod(),
                rate,
                finalFare
        );
    }
}
