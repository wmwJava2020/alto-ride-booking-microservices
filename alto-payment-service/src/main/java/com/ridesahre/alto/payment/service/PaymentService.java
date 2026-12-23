package com.ridesahre.alto.payment.service;
import com.ridesahre.alto.payment.dto.*;
public interface PaymentService { PaymentResponse pay(PaymentRequest request); PaymentResponse getByBookingId(Long bookingId); }
