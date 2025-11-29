package com.example.tourapp.service;

import com.example.tourapp.entity.Booking;
import com.example.tourapp.entity.Payment;

public interface PaymentService {
    Payment processPayment(Booking booking, String method, double amount);
}
