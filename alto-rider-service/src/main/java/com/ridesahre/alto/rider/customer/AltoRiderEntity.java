package com.ridesahre.alto.rider.customer;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="alto_riders")
public class AltoRiderEntity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String firstName; private String lastName; private String pickUpLocation; private String dropOffLocation;
 private LocalDateTime pickUpTime; private LocalDateTime dropOffTime;
 protected AltoRiderEntity() {}
 public AltoRiderEntity(AltoRiders rider){this.firstName=rider.firstName();this.lastName=rider.lastName();this.pickUpLocation=rider.pickUpLocation();this.dropOffLocation=rider.dropOffLocation();this.pickUpTime=rider.pickUpTime();this.dropOffTime=rider.dropOffTime();}
 public Long getId(){return id;} public String getFirstName(){return firstName;} public String getLastName(){return lastName;}
 public String getPickUpLocation(){return pickUpLocation;} public String getDropOffLocation(){return dropOffLocation;}
 public LocalDateTime getPickUpTime(){return pickUpTime;} public LocalDateTime getDropOffTime(){return dropOffTime;}
 public AltoRiders toRecord(){return new AltoRiders(firstName,lastName,pickUpLocation,dropOffLocation,pickUpTime,dropOffTime);}
}
