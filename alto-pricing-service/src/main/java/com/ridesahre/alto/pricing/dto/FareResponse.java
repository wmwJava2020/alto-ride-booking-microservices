package com.ridesahre.alto.pricing.dto;
import com.ridesahre.alto.pricing.model.RidePeriod;
import java.math.BigDecimal;
public record FareResponse(BigDecimal totalRate, RidePeriod ridePeriod, BigDecimal appliedRate, BigDecimal finalFare) {}
