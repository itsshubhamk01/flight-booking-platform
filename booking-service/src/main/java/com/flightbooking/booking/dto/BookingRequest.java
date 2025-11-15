package com.flightbooking.booking.dto;

import java.util.List;

public class BookingRequest {
    private Long userId;
    private Long flightId;
    private Integer numberOfPassengers;
    private List<PassengerDto> passengers;
    
    public BookingRequest() {}
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public Long getFlightId() {
        return flightId;
    }
    
    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }
    
    public Integer getNumberOfPassengers() {
        return numberOfPassengers;
    }
    
    public void setNumberOfPassengers(Integer numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }
    
    public List<PassengerDto> getPassengers() {
        return passengers;
    }
    
    public void setPassengers(List<PassengerDto> passengers) {
        this.passengers = passengers;
    }
}

