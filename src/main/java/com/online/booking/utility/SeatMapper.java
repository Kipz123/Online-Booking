package com.online.booking.utility;

import  com.online.booking.dto.SeatResponse;
import com.online.booking.model.Seat;

public class SeatMapper {
    public static SeatResponse toDto(Seat seat) {
        return new SeatResponse(
            seat.getId(),
            seat.getSeatNumber(),
            seat.getCabinClass(),
            seat.getStatus()
        );
    }
}
