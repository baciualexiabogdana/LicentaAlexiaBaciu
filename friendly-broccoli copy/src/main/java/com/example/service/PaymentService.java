package com.example.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public String processPayment(String paymentToken, double amount) {
        // fake-uim o tranzacție reușită
        return "TX-" + System.currentTimeMillis();
    }
}
