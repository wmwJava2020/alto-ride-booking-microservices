package com.ridesahre.alto.booking.dto;
public record PaymentResponse(Long paymentId,Long bookingId,String status,String transactionReference) {}
