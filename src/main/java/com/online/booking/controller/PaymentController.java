
package com.online.booking.controller;



import com.online.booking.dto.paymentRequest;
import com.online.booking.dto.PaymentResponse;
import com.online.booking.model.Payment;
import com.online.booking.model.Reservation;
import com.online.booking.services.PaymentService;
import com.online.booking.repository.ReservationRepository;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.*;


import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
@RestController
@RequestMapping("/api/payments")

public class PaymentController {
    
    @Autowired
    private final ReservationRepository reservationrepo;
    private final PaymentService paymentService;
    
    public PaymentController(ReservationRepository reservationrepo, PaymentService paymentService ){
        this.reservationrepo = reservationrepo;
        this.paymentService =  paymentService;
    }
    
    @PostMapping
    public PaymentResponse recordPayment(@RequestBody paymentRequest payment){
        return paymentService.recordPayment(payment);
    }
    @GetMapping("/reservation/{reservationId}")
    public List<PaymentResponse> getPaymentsForReservation(@PathVariable Long reservationId){
        return paymentService.getPaymentsForReservation(reservationId);
    }
    @GetMapping
    public List<Payment> getAllPayments(){
        return paymentService.getAllPayments();
    }
}
