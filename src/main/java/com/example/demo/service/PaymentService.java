package com.example.demo.service;

import com.example.demo.entity.Payment;

public interface PaymentService {
    Payment initiatePayment(Payment payment);
    Payment getPayment(String id);
}
