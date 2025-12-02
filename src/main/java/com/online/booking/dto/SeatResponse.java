package com.online.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SeatResponse {
    private Long id;
    private String seatNumber;
    private String cabinClass;
    private String status;
}
