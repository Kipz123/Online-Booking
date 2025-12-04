
package com.online.booking.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name= "flights")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


public class Flight {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    
    private String flightNumber;
    private String origin;
    private String destination;
    
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    
    private String status; 
    
    @OneToMany(mappedBy = "flight", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Seat> seats  = new ArrayList<>();
}
