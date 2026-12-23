package com.ridesahre.alto.payment.entity;
import com.ridesahre.alto.payment.model.PaymentStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
@Entity @Table(name="ride_payments")
public class PaymentEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private Long bookingId;
 @Column(nullable=false) private Long riderId;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal amount;
 @Column(nullable=false,length=3) private String currency;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private PaymentStatus status;
 @Column(nullable=false,unique=true) private String transactionReference=UUID.randomUUID().toString();
 private LocalDateTime createdAt=LocalDateTime.now();
 protected PaymentEntity(){}
 public PaymentEntity(Long bookingId,Long riderId,BigDecimal amount,String currency,PaymentStatus status){
  this.bookingId=bookingId;this.riderId=riderId;this.amount=amount;this.currency=currency;this.status=status;
 }
 public Long getId(){return id;} public Long getBookingId(){return bookingId;} public BigDecimal getAmount(){return amount;}
 public String getCurrency(){return currency;} public PaymentStatus getStatus(){return status;}
 public String getTransactionReference(){return transactionReference;} public LocalDateTime getCreatedAt(){return createdAt;}
}
