package com.example.demo.service;

import com.example.demo.model.PaymentResponse;
import com.example.demo.model.TransferRequest;

public interface PaymentService {
    PaymentResponse transfer(TransferRequest request);
    PaymentResponse getPayment(String paymentId);
}
