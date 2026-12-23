package com.ridesahre.alto.booking.service;
import com.ridesahre.alto.booking.dto.*;
public interface BookingService { BookingResponse create(BookingRequest request); BookingResponse get(Long id); }
