package com.flightbooking.search.service;

import com.flightbooking.search.dto.FlightSearchRequest;
import com.flightbooking.search.model.Flight;
import com.flightbooking.search.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class SearchService {
    
    @Autowired
    private FlightRepository flightRepository;
    
    @Cacheable(value = "flights", key = "#request.origin + '_' + #request.destination + '_' + #request.departureDate")
    public List<Flight> searchFlights(FlightSearchRequest request) {
        LocalDate departureDate = request.getDepartureDate();
        LocalDateTime startOfDay = departureDate.atStartOfDay();
        LocalDateTime endOfDay = departureDate.atTime(LocalTime.MAX);
        
        return flightRepository.findByOriginAndDestinationAndDepartureTimeBetween(
                request.getOrigin(),
                request.getDestination(),
                startOfDay,
                endOfDay
        ).stream()
        .filter(flight -> flight.getStatus().name().equals("AVAILABLE"))
        .filter(flight -> flight.getAvailableSeats() >= (request.getPassengers() != null ? request.getPassengers() : 1))
        .toList();
    }
    
    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
    }
}

