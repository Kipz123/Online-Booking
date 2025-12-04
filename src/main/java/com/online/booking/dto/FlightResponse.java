package com.online.booking.dto;

import java.time.LocalDateTime;

import com.online.booking.model.Flight.FlightBuilder;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime; 

@Data
@AllArgsConstructor
@Builder

public class FlightResponse {
    private Long id;
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status;
    
}
