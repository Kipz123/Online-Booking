package com.online.booking.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "reservations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pnrCode; // unique booking reference
    private String status;  // CREATED, HELD, TICKETED, CANCELLED
    private BigDecimal totalPrice;

    @ManyToMany
    @JsonManagedReference
    @JoinTable(
        name = "reservation_passengers",
        joinColumns = @JoinColumn(name = "reservation_id"),
        inverseJoinColumns = @JoinColumn(name = "passenger_id")
    )
    private List<passanger> passengers = new ArrayList<>();

    @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ReservationSegment> segments = new ArrayList<>();
    
    public void setSegments(List<ReservationSegment> segments) {
    this.segments = (segments == null) ? new ArrayList<>() : segments;
}

    
}