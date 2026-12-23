package com.ridesahre.alto.payment.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record PaymentRequest(@NotNull @Positive Long bookingId,@NotNull @Positive Long riderId,
 @NotNull @DecimalMin("0.01") BigDecimal amount,@NotBlank @Pattern(regexp="USD") String currency) {}
