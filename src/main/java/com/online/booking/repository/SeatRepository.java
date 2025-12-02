
package com.online.booking.repository;

import com.online.booking.model.Seat;
import com.online.booking.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface SeatRepository extends JpaRepository <Seat, Long> {
    List<Seat> findByFlightAndStatus(Flight flight, String status);
    Optional<Seat> findByFlightAndSeatNumber(Long flightId, String seatNumber);
    Seat findBySeatNumber(String seatNumber);
    
}
