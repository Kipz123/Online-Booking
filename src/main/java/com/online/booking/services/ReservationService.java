package com.online.booking.services;

import com.online.booking.dto.ReservationRequest;
import com.online.booking.model.*;
import com.online.booking.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.online.booking.services.PaymentService;
import com.online.booking.services.NotificationService;


import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.ArrayList;

@Service
public class ReservationService {
    @Autowired
    private final ReservationRepository reservationRepository;
    private final SeatRepository seatRepository;
    private final PaymentService paymentService;
    private final NotificationService notificationService;
    private final FlightRepository flightRepository;    
    private final PassengerRepo passengerRepository;
    
    public ReservationService(ReservationRepository reservationRepository,
            SeatRepository seatRepository ,PaymentService paymentService,
            NotificationService notificationService,  FlightRepository flightRepository
        , PassengerRepo passengerRepository) {
        this.reservationRepository = reservationRepository;
        this.seatRepository = seatRepository;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
        this.flightRepository = flightRepository;
        this.passengerRepository = passengerRepository;
    }
    
    
    
    public Reservation createReservation(ReservationRequest request) {
        
        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new RuntimeException("Flight not found for id: " + request.getFlightId()));
    
       
        Seat seat = seatRepository.findById(request.getSeatId())
                .orElseThrow(() -> new RuntimeException("Seat not found: " + request.getSeatNumber()));
        if (seat == null || !"AVAILABLE".equals(seat.getStatus())) {
            throw new RuntimeException("Seat not available: " + request.getSeatNumber());
        }
        List<passanger>  passanger = passengerRepository.findAllById(request.getPassengerIds());
        Reservation reservation = Reservation.builder()
                .pnrCode(UUID.randomUUID().toString().substring(0,6).toUpperCase())
                .status("CREATED")
                .totalPrice(request.getPrice())
                .passengers(passanger)
                .segments(new ArrayList<>())
                .build();
        
        ReservationSegment segment = ReservationSegment.builder()
                .reservation(reservation)
                .flight(flight)
                .seat(seat)
                .segmentOrder(1)
                .build();
        reservation.getSegments().add(segment);
        seat.setStatus("BOOKED");
        seatRepository.save(seat);
        
        return reservationRepository.save(reservation);
    }
    
    public Reservation findByPnr(String PnrCode){
        return reservationRepository.findByPnrCode(PnrCode);
    }
    
     public Reservation cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setStatus("CANCELLED");
        if (reservation.getSegments() == null) {
             reservation.setSegments(new ArrayList<>());
        }
        for (ReservationSegment segment : reservation.getSegments()) {
            Seat seat = segment.getSeat();
            if (seat != null) {
                seat.setStatus("AVAILABLE");
                seatRepository.save(seat);
            }else{
                throw new RuntimeException("Seat not found");
            }
        }
        
        paymentService.refundPayments(reservation);
        
        /*  for(passanger passenger : reservation.getPassengers()){
         String subject = "Booking Cancelled - PNR" + reservation.getPnrCode();
         String body = "Dear " + passenger.getFirstName() + " " + passenger.getLastName() + ",\n\n" +
                 "Your reservation (PNR: " + reservation.getPnrCode() + ") has been cancelled.\n"+
                  "Any payments made have been refunded.\n\n" +
                 "We hope to serve you again soon.\n\n" +
                 "Best regards, \nAirline Booking System";
         notificationService.sendTicketEmail(passenger.getEmail(), subject, body);
     };*/
        return reservationRepository.save(reservation);
    }
}
        