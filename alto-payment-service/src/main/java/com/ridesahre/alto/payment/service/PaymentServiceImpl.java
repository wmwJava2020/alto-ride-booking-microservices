package com.ridesahre.alto.payment.service;
import com.ridesahre.alto.payment.dto.*;
import com.ridesahre.alto.payment.entity.PaymentEntity;
import com.ridesahre.alto.payment.model.PaymentStatus;
import com.ridesahre.alto.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class PaymentServiceImpl implements PaymentService {
 private final PaymentRepository repo;
 public PaymentServiceImpl(PaymentRepository repo){this.repo=repo;}
 @Transactional public PaymentResponse pay(PaymentRequest r){
  var existing=repo.findByBookingId(r.bookingId());
  if(existing.isPresent()) return map(existing.get());
  // Demo only: simulate an approved payment. Replace with a payment gateway integration.
  PaymentEntity saved=repo.save(new PaymentEntity(r.bookingId(),r.riderId(),r.amount(),r.currency(),PaymentStatus.APPROVED));
  return map(saved);
 }
 @Transactional(readOnly=true) public PaymentResponse getByBookingId(Long id){return map(repo.findByBookingId(id).orElseThrow(()->new IllegalArgumentException("Payment not found for booking: "+id)));}
 private PaymentResponse map(PaymentEntity e){return new PaymentResponse(e.getId(),e.getBookingId(),e.getAmount(),e.getCurrency(),e.getStatus(),e.getTransactionReference(),e.getCreatedAt());}
}
