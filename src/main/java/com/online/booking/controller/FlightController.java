
package com.online.booking.controller;

import com.online.booking.model.Flight;
import com.online.booking.dto.FlightRequest;
import com.online.booking.dto.SeatResponse;
import com.online.booking.services.FlightService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.online.booking.dto.FlightResponse;
import com.online.booking.repository.FlightRepository;   


import java.util.List;

@RestController
@RequestMapping("/api/flight")

public class FlightController {
    
    @Autowired
    private final FlightService flightService;
    @Autowired
    private FlightRepository flightRepo;
    
    public FlightController(FlightService flightService){
        this.flightService = flightService;
    }
   
    @PostMapping
    public Flight createFlight(@RequestBody FlightRequest request){
        return flightService.createFlight(request);
    }
    
    @GetMapping("/search")
    public List<Flight> searchFlight(@RequestParam String origin, @RequestParam String destination){
        return flightService.searchFlight(origin, destination);
    }
   
    
    
    @GetMapping("/{id}")
    public Flight getFlight(@PathVariable Long id){
        return flightService.getFlightById(id);
    }

    @GetMapping("{id}/seats")
    public List<SeatResponse> getAvailableSeats(@PathVariable Long id){
        return flightService.getAvailableSeats(id);
    }
    @GetMapping
    public List<Flight>getAllFlights(){
        return flightRepo.findAll();
    }
    
}
