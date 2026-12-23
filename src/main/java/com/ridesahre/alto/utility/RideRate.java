package com.ridesahre.alto.utility;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Author: Wondafrash
 * Date: 12/19/2026
 * Time: 3:39 PM
 */

public class RideRate {
    private RideRate() {}

    public static final BigDecimal MIDDAY_RATE =
            new BigDecimal("1.5");

    public static final BigDecimal MIDNIGHT_RATE =
            new BigDecimal("2.0");

    public static final BigDecimal WEEKEND_RATE =
            new BigDecimal("1.8");

    public static final BigDecimal AFTERNOON_RATE =
            new BigDecimal("1.2");
}
