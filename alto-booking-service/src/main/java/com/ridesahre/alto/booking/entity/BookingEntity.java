package com.ridesahre.alto.booking.entity;
import com.ridesahre.alto.booking.model.*;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="ride_bookings")
public class BookingEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long riderId;
 private String pickupLocation; private String dropoffLocation;
 private LocalDateTime pickupTime; private LocalDateTime dropoffTime;
 @Column(precision=12,scale=2) private BigDecimal baseFare;
 @Enumerated(EnumType.STRING) private RidePeriod ridePeriod;
 @Column(precision=12,scale=2) private BigDecimal finalFare;
 @Enumerated(EnumType.STRING) private BookingStatus status;
 private Long paymentId;
 private LocalDateTime createdAt=LocalDateTime.now();
 protected BookingEntity(){}
 public BookingEntity(Long riderId,String pickupLocation,String dropoffLocation,LocalDateTime pickupTime,LocalDateTime dropoffTime,BigDecimal baseFare,RidePeriod ridePeriod,BigDecimal finalFare){
  this.riderId=riderId;this.pickupLocation=pickupLocation;this.dropoffLocation=dropoffLocation;this.pickupTime=pickupTime;this.dropoffTime=dropoffTime;this.baseFare=baseFare;this.ridePeriod=ridePeriod;this.finalFare=finalFare;this.status=BookingStatus.PENDING_PAYMENT;
 }
 public Long getId(){return id;} public Long getRiderId(){return riderId;} public String getPickupLocation(){return pickupLocation;}
 public String getDropoffLocation(){return dropoffLocation;} public LocalDateTime getPickupTime(){return pickupTime;}
 public LocalDateTime getDropoffTime(){return dropoffTime;} public BigDecimal getBaseFare(){return baseFare;}
 public RidePeriod getRidePeriod(){return ridePeriod;} public BigDecimal getFinalFare(){return finalFare;}
 public BookingStatus getStatus(){return status;} public Long getPaymentId(){return paymentId;}
 public void confirm(Long paymentId){this.paymentId=paymentId;this.status=BookingStatus.CONFIRMED;}
 public void paymentFailed(){this.status=BookingStatus.PAYMENT_FAILED;}
}
