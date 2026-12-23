package com.ridesahre.alto.pricing.dto;
import com.ridesahre.alto.pricing.model.RidePeriod;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record FareRequest(@NotNull @DecimalMin("0.01") BigDecimal totalRate, @NotNull RidePeriod ridePeriod) {}
