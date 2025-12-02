package com.online.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SegmentResponse {
    private Long id;
    private int segmentOrder;
    private FlightResponse flight;
    private SeatResponse seat;
}
