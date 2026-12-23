package com.ridesahre.alto.booking.repository;
import com.ridesahre.alto.booking.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookingRepository extends JpaRepository<BookingEntity,Long> {}
