
package com.online.booking.controller;

import com.online.booking.dto.ReservationRequest;
import com.online.booking.dto.ReservationResponse;
import com.online.booking.model.*;
import com.online.booking.services.ReservationService;
import com.online.booking.repository.FlightRepository;
import com.online.booking.repository.PassengerRepo;
import com.online.booking.repository.SeatRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.online.booking.utility.ReservationMapper;
import java.util.List;

@RestController
@RequestMapping("/api/reservation")

public class ReservationController {
    @Autowired
    private final ReservationService reservationService;
    private final PassengerRepo passengerRepository;
    private final FlightRepository flightRepository;
    private final SeatRepository seatRepository;
    
    public ReservationController(ReservationService reservationService,
                                 PassengerRepo passengerRepository,
                                 FlightRepository flightRepository,
                                 SeatRepository seatRepository) {
        this.reservationService = reservationService;
        this.passengerRepository = passengerRepository;
        this.flightRepository = flightRepository;
        this.seatRepository = seatRepository;
    }
    
    @PostMapping
    //public Reservation CreateReservation(@RequestBody ReservationRequest request){
      //  List<passanger> passengers = passengerRepository.findAllById(request.getPassengerIds());
        //Flight flight = flight = flightRepository.findById(request.getFlightId()).orElseThrow();
        //Seat seat = seatRepository.findByFlightAndSeatNumber(flight, request.getSeatNumber());
       // return reservationService.createReservation(passengers, flight, seat, request.getPrice());
    //}
        public ReservationResponse createReservation(@RequestBody ReservationRequest request) {
        Reservation reservation = reservationService.createReservation(request);
        return ReservationMapper.toDto(reservation);
        }
    
    @GetMapping("/{pnrCode}")
    public Reservation getReservation(@PathVariable String pnrCode){
        return reservationService.findByPnr(pnrCode);
    }
    @DeleteMapping("/{id}")
    public void cancelReservation(@PathVariable Long id){
        reservationService.cancelReservation(id);
    }
}
