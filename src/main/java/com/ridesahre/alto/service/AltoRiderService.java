package com.ridesahre.alto.service;

import com.ridesahre.alto.customer.AltoRiderEntity;
import com.ridesahre.alto.customer.AltoRiders;
import com.ridesahre.alto.utility.AltoEnum;

import java.util.List;

public sealed interface AltoRiderService permits AltoRiderServiceImpl {

    AltoRiders createRider(AltoRiders rider);

    List<AltoRiders> getAllRiders();

    AltoRiders getRiderById(Long id);

    //AltoRiders calculateRate(AltoEnum rideTime);

    void deleteRider(Long id);
}
