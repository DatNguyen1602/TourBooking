package com.example.tourapp.controller;

import com.example.tourapp.entity.Booking;
import com.example.tourapp.entity.Payment;
import com.example.tourapp.repository.BookingRepository;
import com.example.tourapp.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final BookingRepository bookingRepository;

    @PostMapping("/pay/{bookingId}")
    public ResponseEntity<Payment> pay(@PathVariable Long bookingId, @RequestParam String method, @RequestParam double amount) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow();
        Payment p = paymentService.processPayment(booking, method, amount);
        return ResponseEntity.ok(p);
    }
}
