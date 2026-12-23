package com.ridesahre.alto.customer;

import com.ridesahre.alto.utility.AltoEnum;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Author: Wondafrash
 * Date: 12/19/2026
 * Time: 4:11 PM
 */


public record RideRateRequest(
        @NotNull(message = "Base fare is required")
        @DecimalMin(value = "0.01",
                message = "Base fare must be greater than zero")
        BigDecimal baseFare,

        @NotNull(message = "Ride period is required")
        AltoEnum ridePeriod
) {
}
