
package com.online.booking.services;
import com.online.booking.dto.paymentRequest;
import com.online.booking.dto.PaymentResponse;
import com.online.booking.model.Payment;
import com.online.booking.repository.ReservationRepository;
import com.online.booking.model.Reservation;
import com.online.booking.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


@Service

public class PaymentService {
    @Autowired
    
    private final PaymentRepository paymentRepo;
    @Autowired
    private final ReservationRepository reservationRepository;
    
    public PaymentService(PaymentRepository paymentRepo,ReservationRepository reservationRepository){
        this.paymentRepo = paymentRepo;
        this.reservationRepository =reservationRepository;
    }
    
public PaymentResponse recordPayment(paymentRequest request) {
        Reservation reservation = reservationRepository.findById(request.getReservationId())
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        Payment payment = Payment.builder()
                .reservation(reservation)
                .amount(request.getAmount())
                .provider(request.getMethod())
                .Status("PAID")
                .currency("Ksh")
                .transactionRef(UUID.randomUUID().toString().substring(0,7).toUpperCase())
                .timestamp(java.time.LocalDateTime.now())
                .build();
        reservation.setStatus("CONFIRMED");
        reservation.setTotalPrice(request.getAmount());
        Payment saved = paymentRepo.save(payment);
        reservationRepository.save(reservation);

        return mapToResponse(saved);
    }
    public List<Payment> getPaymentsForReservation(Reservation reservation) {
        return paymentRepo.findByReservation(reservation);
            
    } 
    
     public List<PaymentResponse> getPaymentsForReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        return paymentRepo.findByReservation(reservation)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    
    public Payment getPaymentByTransactionId(String transactionRef) {
        return paymentRepo.findByTransactionRef(transactionRef);
            
    } 
     public void refundPayments(Reservation reservation) {
        List<Payment> payments = paymentRepo.findByReservation(reservation);
        for (Payment payment : payments) {
            payment.setStatus("REFUNDED");
            paymentRepo.save(payment);
        }
    }
      private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .reservationPnr(payment.getReservation().getPnrCode())
                .amount(payment.getAmount())
                .method(payment.getProvider())
                .status(payment.getStatus())
                .timestamp(payment.getTimestamp())
                .build();
    }
        public List<Payment> getAllPayments(){
            return paymentRepo.findAll();
        }
}
