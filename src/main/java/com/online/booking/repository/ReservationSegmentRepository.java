
package com.online.booking.repository;

import com.online.booking.model.ReservationSegment;
import com.online.booking.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationSegmentRepository extends JpaRepository<ReservationSegment, Long> {
    List<ReservationSegment> findByReservation(Reservation reservation);
}