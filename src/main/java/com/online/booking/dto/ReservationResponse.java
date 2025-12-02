package com.online.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import java.math.BigDecimal;


@Data
@AllArgsConstructor

public class ReservationResponse {
    private Long id;
    private String pnrCode;
    private String status;
    private BigDecimal totalPrice;
    private List<PassangerResponse> passengers;
    private List<SegmentResponse> segments;
    
}
