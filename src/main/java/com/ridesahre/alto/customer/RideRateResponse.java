package com.ridesahre.alto.customer;

import com.ridesahre.alto.utility.AltoEnum;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Author: Wondafrash
 * Date: 12/19/2026
 * Time: 4:12 PM
 */

public record RideRateResponse(
        BigDecimal totalRate,

        AltoEnum ridePeriod,

        BigDecimal appliedRate,

        BigDecimal finalFare
) {
}
