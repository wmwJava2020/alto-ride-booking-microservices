package com.ridesahre.alto.controller;

import com.ridesahre.alto.customer.RideRateRequest;
import com.ridesahre.alto.customer.RideRateResponse;
import com.ridesahre.alto.service.RidePricingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author: Wondafrash
 * Date: 12/19/2026
 * Time: 4:18 PM
 */

@RestController
@RequestMapping("/api/rides/pricing")
public class RidePricingController {

    //POST http://localhost:3388/api/rides/pricing/calculate

    private final RidePricingService pricingService;

    public RidePricingController(
            RidePricingService pricingService) {
        this.pricingService = pricingService;
    }

    @PostMapping("/calculate")
    public RideRateResponse calculateFare(
            @Valid @RequestBody RideRateRequest request) {

        return pricingService.calculateFare(request);
    }
}
