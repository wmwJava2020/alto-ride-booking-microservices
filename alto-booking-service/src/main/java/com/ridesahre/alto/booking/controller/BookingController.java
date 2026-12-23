package com.ridesahre.alto.booking.controller;
import com.ridesahre.alto.booking.dto.*;
import com.ridesahre.alto.booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service;
 public BookingController(BookingService service){this.service=service;}
 @PostMapping public ResponseEntity<BookingResponse> create(@Valid @RequestBody BookingRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping("/{id}") public BookingResponse get(@PathVariable Long id){return service.get(id);}
}
