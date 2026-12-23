package com.ridesahre.alto.booking.dto;
import com.ridesahre.alto.booking.model.RidePeriod;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record BookingRequest(
    @NotNull @Positive Long riderId,
    @NotBlank String pickupLocation,
    @NotBlank String dropoffLocation,
    @NotNull @Future LocalDateTime pickupTime,
    @NotNull LocalDateTime dropoffTime,
    @NotNull @DecimalMin("0.01") BigDecimal baseFare,
    @NotNull RidePeriod ridePeriod
) {}
