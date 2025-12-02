
package com.online.booking.dto;


import lombok.*;

import java.math.BigDecimal;


@Data


public class paymentRequest {
    
    private Long reservationId;
    private BigDecimal amount;
    private String method;
    
   
   
    
    
}
