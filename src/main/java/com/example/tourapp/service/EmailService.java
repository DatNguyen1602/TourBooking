package com.example.tourapp.service;

public interface EmailService {
    void sendOtp(String to, String code);
    void sendSimple(String to, String subject, String body);
}
