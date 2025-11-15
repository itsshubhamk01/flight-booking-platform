package com.flightbooking.search.controller;

import com.flightbooking.search.dto.FlightSearchRequest;
import com.flightbooking.search.model.Flight;
import com.flightbooking.search.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "*")
public class SearchController {
    
    @Autowired
    private SearchService searchService;
    
    @GetMapping("/flights")
    public ResponseEntity<List<Flight>> searchFlights(
            @RequestParam String origin,
            @RequestParam String destination,
            @RequestParam String departureDate,
            @RequestParam(required = false, defaultValue = "1") Integer passengers) {
        
        FlightSearchRequest request = new FlightSearchRequest();
        request.setOrigin(origin);
        request.setDestination(destination);
        request.setDepartureDate(java.time.LocalDate.parse(departureDate));
        request.setPassengers(passengers);
        
        List<Flight> flights = searchService.searchFlights(request);
        return ResponseEntity.ok(flights);
    }
    
    @GetMapping("/flights/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        try {
            Flight flight = searchService.getFlightById(id);
            return ResponseEntity.ok(flight);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

