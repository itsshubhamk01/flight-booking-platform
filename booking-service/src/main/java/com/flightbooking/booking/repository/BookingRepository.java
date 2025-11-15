package com.flightbooking.booking.repository;

import com.flightbooking.booking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByFlightId(Long flightId);
    List<Booking> findByStatus(com.flightbooking.booking.model.BookingStatus status);
}

