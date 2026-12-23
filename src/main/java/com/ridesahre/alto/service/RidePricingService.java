package com.ridesahre.alto.service;

import com.ridesahre.alto.customer.RideRateRequest;
import com.ridesahre.alto.customer.RideRateResponse;

public interface RidePricingService {
    RideRateResponse calculateFare(RideRateRequest request);
}
