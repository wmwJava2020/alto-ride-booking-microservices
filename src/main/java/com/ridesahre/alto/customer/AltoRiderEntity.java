package com.ridesahre.alto.customer;

import com.ridesahre.alto.utility.AltoEnum;
import com.ridesahre.alto.utility.RideRate;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alto_riders")
public class AltoRiderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String pickUpLocation;
    private String dropOffLocation;
    private LocalDateTime pickUpTime;
    private LocalDateTime dropOffTime;
    @Enumerated(EnumType.STRING)
    private AltoEnum ridePeriod;
    //private RideRate rideRate;

    protected AltoRiderEntity() {
        // Required by JPA
    }

    public AltoRiderEntity(AltoRiders rider) {
        this.firstName = rider.firstName();
        this.lastName = rider.lastName();
        this.pickUpLocation = rider.pickUpLocation();
        this.dropOffLocation = rider.dropOffLocation();
        this.pickUpTime = rider.pickUpTime();
        this.dropOffTime = rider.dropOffTime();
        //this.rideRate = rider.rideRate();
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPickUpLocation() { return pickUpLocation; }
    public String getDropOffLocation() { return dropOffLocation; }
    public LocalDateTime getPickUpTime() { return pickUpTime; }
    public LocalDateTime getDropOffTime() { return dropOffTime; }
    //public RideRate rideRate() { return rideRate; }

    public AltoRiders toRecord() {
        return new AltoRiders(firstName, lastName, pickUpLocation,
                dropOffLocation, pickUpTime, dropOffTime, null);
    }
}
