package com.ridesahre.alto.booking.dto;
import java.math.BigDecimal;
public record PaymentRequest(Long bookingId,Long riderId,BigDecimal amount,String currency) {}
