package com.ridesahre.alto.customer;

import com.ridesahre.alto.utility.RideRate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.ridesahre.alto.utility.AltoEnum;

import java.time.LocalDateTime;

public record AltoRiders(

        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotBlank(message = "Pick-up location is required")
        String pickUpLocation,

        @NotBlank(message = "Drop-off location is required")
        String dropOffLocation,

        @NotNull(message = "Pick-up time is required")
        LocalDateTime pickUpTime,

        @NotNull(message = "Drop-off time is required")
        LocalDateTime dropOffTime,

        @NotBlank(message = "Ride rate is required")
        RideRate rideRate

) {
}
