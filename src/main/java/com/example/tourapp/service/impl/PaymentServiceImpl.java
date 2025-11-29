package com.example.tourapp.service.impl;

import com.example.tourapp.entity.Booking;
import com.example.tourapp.entity.Payment;
import com.example.tourapp.repository.BookingRepository;
import com.example.tourapp.repository.PaymentRepository;
import com.example.tourapp.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    @Override
    public Payment processPayment(Booking booking, String method, double amount) {
        // stub - integrate with payment provider
        Payment p = Payment.builder()
                .booking(booking)
                .method(method)
                .amount(BigDecimal.valueOf(amount))
                .transactionCode("TXN-" + System.currentTimeMillis())
                .build();
        paymentRepository.save(p);
        booking.setPaymentStatus("PAID");
        bookingRepository.save(booking);
        return p;
    }
}
