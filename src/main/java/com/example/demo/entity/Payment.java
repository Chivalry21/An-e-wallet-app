package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Payment {
    @Id
    private String paymentId;
    private String paymentType;
    private double amount;
    private String currency;
    private String description;
    private String status;
    private String paymentDate;
    private String paymentMethod;
}
