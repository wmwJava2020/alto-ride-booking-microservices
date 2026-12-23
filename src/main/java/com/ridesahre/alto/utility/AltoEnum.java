package com.ridesahre.alto.utility;
import java.math.BigDecimal;

public enum AltoEnum {
    MIDDAY(RideRate.MIDDAY_RATE),
    MIDNIGHT(RideRate.MIDNIGHT_RATE),
    WEEKEND(RideRate.WEEKEND_RATE),
    AFTERNOON(RideRate.AFTERNOON_RATE);

    private final BigDecimal rate;

    AltoEnum(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getRate() {
        return rate;
    }
}
