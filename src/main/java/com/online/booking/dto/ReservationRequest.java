
package com.online.booking.dto;


import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ReservationRequest {
    private Long  seatId;
    private List<Long> passengerIds;   // IDs of passengers
    private Long flightId;             // Flight to book
    private String seatNumber;         // Seat to assign
    private BigDecimal price;          // Total price
}
