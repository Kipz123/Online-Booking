package com.online.booking.utility;


import com.online.booking.dto.*;
import com.online.booking.model.*;

import java.util.List;
import java.util.stream.Collectors;

public class ReservationMapper {

    public static ReservationResponse toDto(Reservation reservation) {
        List<PassangerResponse> passengerDtos = reservation.getPassengers().stream()
                .map(p -> new PassangerResponse(
                        p.getId(),
                        p.getFirstName(),
                        p.getLastName(),
                        p.getEmail(),
                        p.getPhone()
                ))
                .collect(Collectors.toList());

        List<SegmentResponse> segmentDtos = reservation.getSegments().stream()
                .map(s -> new SegmentResponse(
                        s.getId(),
                        s.getSegmentOrder(),
                        new FlightResponse(
                                s.getFlight().getId(),
                                s.getFlight().getFlightNumber(),
                                s.getFlight().getOrigin(),
                                s.getFlight().getDestination(),
                                s.getFlight().getDeparture() != null ? s.getFlight().getDeparture().toString() : null,
                                s.getFlight().getArrivalTime() != null ? s.getFlight().getArrivalTime().toString() : null,
                                s.getFlight().getStatus()
                        ),
                        new SeatResponse(
                                s.getSeat().getId(),
                                s.getSeat().getSeatNumber(),
                                s.getSeat().getCabinClass(),
                                s.getSeat().getStatus()
                        )
                ))
                .collect(Collectors.toList());

        return new ReservationResponse(
                reservation.getId(),
                reservation.getPnrCode(),
                reservation.getStatus(),
                reservation.getTotalPrice(),
                passengerDtos,
                segmentDtos
        );
    }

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

}
