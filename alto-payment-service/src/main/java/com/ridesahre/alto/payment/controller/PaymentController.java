package com.ridesahre.alto.payment.controller;
import com.ridesahre.alto.payment.dto.*;
import com.ridesahre.alto.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/payments")
public class PaymentController {
 private final PaymentService service;
 public PaymentController(PaymentService service){this.service=service;}
 @PostMapping public ResponseEntity<PaymentResponse> pay(@Valid @RequestBody PaymentRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.pay(r));}
 @GetMapping("/booking/{bookingId}") public PaymentResponse get(@PathVariable Long bookingId){return service.getByBookingId(bookingId);}
}
