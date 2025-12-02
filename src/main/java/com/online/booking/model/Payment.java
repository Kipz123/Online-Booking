
package com.online.booking.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name ="payments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    
    private String provider;
    private String transactionRef;
    private BigDecimal amount;
    private String currency;
    private String Status;
    private LocalDateTime timestamp;
    
    @ManyToOne
    @JoinColumn(name = "reservation_id")
    
    private Reservation reservation;
    
    
}
