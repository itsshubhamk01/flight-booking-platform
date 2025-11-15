package com.flightbooking.payment.service;

import com.flightbooking.payment.dto.PaymentRequest;
import com.flightbooking.payment.model.Payment;
import com.flightbooking.payment.model.PaymentMethod;
import com.flightbooking.payment.model.PaymentStatus;
import com.flightbooking.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    public Payment processPayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setBookingId(request.getBookingId());
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(PaymentMethod.valueOf(request.getPaymentMethod().toUpperCase()));
        
        // Simulate payment processing
        boolean paymentSuccess = processPaymentGateway(request);
        
        if (paymentSuccess) {
            payment.setStatus(PaymentStatus.COMPLETED);
            payment.setTransactionId(UUID.randomUUID().toString());
            
            // Extract last 4 digits of card
            if (request.getCardNumber() != null && request.getCardNumber().length() >= 4) {
                payment.setCardLastFour(request.getCardNumber().substring(request.getCardNumber().length() - 4));
            }
            
            // Determine card type (simplified)
            if (request.getCardNumber() != null && request.getCardNumber().startsWith("4")) {
                payment.setCardType("VISA");
            } else if (request.getCardNumber() != null && request.getCardNumber().startsWith("5")) {
                payment.setCardType("MASTERCARD");
            }
        } else {
            payment.setStatus(PaymentStatus.FAILED);
        }
        
        return paymentRepository.save(payment);
    }
    
    private boolean processPaymentGateway(PaymentRequest request) {
        // Simulate payment gateway processing
        // In real implementation, this would call an external payment gateway API
        // For demo purposes, we'll simulate success for valid card numbers
        
        if (request.getCardNumber() == null || request.getCardNumber().length() < 13) {
            return false;
        }
        
        // Simulate 95% success rate
        return Math.random() > 0.05;
    }
    
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
    
    public Payment getPaymentByBookingId(Long bookingId) {
        return paymentRepository.findByBookingId(bookingId)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Payment not found for booking"));
    }
    
    public Payment refundPayment(Long paymentId) {
        Payment payment = getPaymentById(paymentId);
        payment.setStatus(PaymentStatus.REFUNDED);
        return paymentRepository.save(payment);
    }
}

