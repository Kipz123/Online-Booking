package com.online.booking.services;

import com.online.booking.dto.FlightRequest;
import com.online.booking.dto.SeatResponse;
import com.online.booking.dto.FlightResponse;
import com.online.booking.model.Flight;
import com.online.booking.model.Seat;
import com.online.booking.repository.FlightRepository;
import com.online.booking.repository.SeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.time.LocalDateTime;
import java.util.ArrayList;
import com.online.booking.utility.SeatMapper;



@Service
public class FlightService {

    private final FlightRepository flightRepository;
    private final SeatRepository seatRepository;

    public FlightService(FlightRepository flightRepository, SeatRepository seatRepository) {
        this.flightRepository = flightRepository;
        this.seatRepository = seatRepository;
    }

   
    public Flight createFlight(FlightRequest request) {
        Flight flight = Flight.builder()
                .flightNumber(request.getFlightNumber())
                .origin(request.getOrigin())
                .destination(request.getDestination())
                .departureTime(request.getDepartureTime())
                .arrivalTime(request.getArrivalTime())
                .status(request.getStatus())
                .build();

        flightRepository.save(flight);

        List<Seat> seatList = new ArrayList<>(); 
        
        for (int i = 1; i <= request.getEconomyCount() ; i++) {
            Seat seat = Seat.builder()
                    .seatNumber("E" + i)
                    .status("AVAILABLE")
                    .cabinClass("ECONOMY")
                    .flight(flight)
                    .build();
            seatList.add(seat);
        }

      
        for (int i = 1; i <= request.getBusinessCount(); i++) {
            Seat seat = Seat.builder()
                    .seatNumber("B" + i)
                    .status("AVAILABLE")
                    .cabinClass("BUSINESS")
                    .flight(flight)
                    .build();
           seatList.add(seat);
        }

      
        for (int i = 1; i <= request.getFirstCount(); i++) {
            Seat seat = Seat.builder()
                    .seatNumber("F" + i)
                    .status("AVAILABLE")
                    .cabinClass("FIRST")
                    .flight(flight)
                    .build();
            seatList.add(seat);
        }

        flight.setSeats(seatList);
        seatRepository.saveAll(seatList);

        return flight;
    }
      public List<Flight> searchFlight(String origin, String destination){
        return flightRepository.findByOriginAndDestination(origin, destination);
    }
  
    
    public Flight getFlightById(Long id){
        return flightRepository.findById(id).orElse(null);
        
    }

    public List<SeatResponse> getAvailableSeats(Long flightId){
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found for id: " + flightId));
        List<Seat> seats = seatRepository.findByFlightAndStatus(flight, "AVAILABLE");

        
        return seats.stream()
                .map(SeatMapper::toDto )
                .toList();
    }

    
}
