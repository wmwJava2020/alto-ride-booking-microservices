package com.ridesahre.alto.pricing.model;
import java.math.BigDecimal;
public enum RidePeriod {
    MIDDAY("1.5"), MIDNIGHT("2.0"), WEEKEND("1.8"), AFTERNOON("1.2");
    private final BigDecimal rate;
    RidePeriod(String rate){this.rate=new BigDecimal(rate);}
    public BigDecimal getRate(){return rate;}
}
