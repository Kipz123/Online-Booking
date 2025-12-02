package com.online.booking.dto;

import java.time.LocalDateTime;

import lombok.*;

@Data
public class FlightRequest {
    private String flightNumber;
    private String origin;
    private String destination;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private String status;
    private int economyCount;
    private int businessCount;
    private int firstCount;
}