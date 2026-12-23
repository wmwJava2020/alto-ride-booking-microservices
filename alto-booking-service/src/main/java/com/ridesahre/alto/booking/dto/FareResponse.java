package com.ridesahre.alto.booking.dto;
import com.ridesahre.alto.booking.model.RidePeriod;
import java.math.BigDecimal;
public record FareResponse(BigDecimal totalRate,RidePeriod ridePeriod,BigDecimal appliedRate,BigDecimal finalFare) {}
