package com.flightbooking.booking.service;

import com.flightbooking.booking.dto.BookingRequest;
import com.flightbooking.booking.dto.PassengerDto;
import com.flightbooking.booking.model.Booking;
import com.flightbooking.booking.model.Passenger;
import com.flightbooking.booking.model.PassengerType;
import com.flightbooking.booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Value("${flight.search.service.url}")
    private String searchServiceUrl;
    
    private final WebClient webClient;
    
    public BookingService() {
        this.webClient = WebClient.builder().build();
    }
    
    public Booking createBooking(BookingRequest request) {
        // Verify flight availability by calling search service
        Flight flight = getFlightFromSearchService(request.getFlightId());
        
        if (flight == null) {
            throw new RuntimeException("Flight not found");
        }
        
        if (flight.getAvailableSeats() < request.getNumberOfPassengers()) {
            throw new RuntimeException("Not enough seats available");
        }
        
        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setFlightId(request.getFlightId());
        booking.setFlightNumber(flight.getFlightNumber());
        booking.setNumberOfPassengers(request.getNumberOfPassengers());
        booking.setTotalAmount(flight.getPrice().multiply(BigDecimal.valueOf(request.getNumberOfPassengers())));
        booking.setStatus(com.flightbooking.booking.model.BookingStatus.PENDING);
        
        // Add passengers
        List<Passenger> passengers = request.getPassengers().stream()
                .map(dto -> {
                    Passenger passenger = new Passenger();
                    passenger.setBooking(booking);
                    passenger.setFirstName(dto.getFirstName());
                    passenger.setLastName(dto.getLastName());
                    passenger.setEmail(dto.getEmail());
                    passenger.setPhoneNumber(dto.getPhoneNumber());
                    passenger.setPassportNumber(dto.getPassportNumber());
                    passenger.setType(PassengerType.valueOf(dto.getType().toUpperCase()));
                    return passenger;
                })
                .collect(Collectors.toList());
        
        booking.setPassengers(passengers);
        
        return bookingRepository.save(booking);
    }
    
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }
    
    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    public Booking cancelBooking(Long id) {
        Booking booking = getBookingById(id);
        booking.setStatus(com.flightbooking.booking.model.BookingStatus.CANCELLED);
        booking.setCancellationDate(java.time.LocalDateTime.now());
        return bookingRepository.save(booking);
    }
    
    private Flight getFlightFromSearchService(Long flightId) {
        try {
            return webClient.get()
                    .uri(searchServiceUrl + "/api/search/flights/" + flightId)
                    .retrieve()
                    .bodyToMono(Flight.class)
                    .block();
        } catch (Exception e) {
            return null;
        }
    }
    
    // Inner class for Flight DTO
    private static class Flight {
        private Long id;
        private String flightNumber;
        private BigDecimal price;
        private Integer availableSeats;
        
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getFlightNumber() { return flightNumber; }
        public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
        public BigDecimal getPrice() { return price; }
        public void setPrice(BigDecimal price) { this.price = price; }
        public Integer getAvailableSeats() { return availableSeats; }
        public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
    }
}

