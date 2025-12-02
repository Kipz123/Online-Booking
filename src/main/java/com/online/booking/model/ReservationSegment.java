package com.online.booking.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reservation_segments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationSegment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer segmentOrder;

    @ManyToOne
    @JoinColumn(name = "reservation_id")
    @JsonBackReference
    private Reservation reservation;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    
    private Flight flight;

    @OneToOne
    @JoinColumn(name = "seat_id")
   @JsonBackReference
    private Seat seat;
}