package com.ridesahre.alto.pricing.controller;
import com.ridesahre.alto.pricing.dto.*;
import com.ridesahre.alto.pricing.service.PricingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/rides/pricing")
public class PricingController {
    private final PricingService service;
    public PricingController(PricingService service){this.service=service;}
    @PostMapping("/calculate") public FareResponse calculate(@Valid @RequestBody FareRequest request){return service.calculate(request);}
}
