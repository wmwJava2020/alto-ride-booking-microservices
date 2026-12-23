package com.ridesahre.alto.rider.service;
import com.ridesahre.alto.rider.customer.AltoRiders;
import java.util.List;
public interface AltoRiderService { AltoRiders createRider(AltoRiders rider); List<AltoRiders> getAllRiders(); AltoRiders getRiderById(Long id); void deleteRider(Long id); }
