package com.example.demo.model;

import lombok.Data;

@Data
public class TransferRequest {
    private String accountId;
    private String paymentId;
    private double amount;
}
