package com.ridesahre.alto.controller;

import com.ridesahre.alto.customer.AltoRiders;
import com.ridesahre.alto.service.AltoRiderService;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/riders")
@Table(name = "alto")
public class AltoRiderController {

    private final AltoRiderService riderService;

    public AltoRiderController(AltoRiderService riderService) {
        this.riderService = riderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AltoRiders createRider(@Valid @RequestBody AltoRiders rider) {
        return riderService.createRider(rider);
    }

    @GetMapping
    public List<AltoRiders> getAllRiders() {
        return riderService.getAllRiders();
    }

    @GetMapping("/{id}")
    public AltoRiders getRiderById(@PathVariable Long id) {
        return riderService.getRiderById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRider(@PathVariable Long id) {
        riderService.deleteRider(id);
    }
}
