
package com.online.booking.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class Seat {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    
    private String seatNumber;
    private String cabinClass;
    private String status;
    
    @ManyToOne
    @JoinColumn(name="flight_id")
    @JsonBackReference
    private Flight flight;
    
    @OneToOne(mappedBy = "seat")
    @JsonManagedReference
    private ReservationSegment reservationSegment;
    
}
