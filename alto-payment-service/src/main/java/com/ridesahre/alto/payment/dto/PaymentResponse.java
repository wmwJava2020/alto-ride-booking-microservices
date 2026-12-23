package com.ridesahre.alto.payment.dto;
import com.ridesahre.alto.payment.model.PaymentStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public record PaymentResponse(Long paymentId,Long bookingId,BigDecimal amount,String currency,
 PaymentStatus status,String transactionReference,LocalDateTime createdAt) {}
