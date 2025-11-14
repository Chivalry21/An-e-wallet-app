package com.example.demo.service;

import com.example.demo.entity.Account;
import com.example.demo.entity.Payment;
import com.example.demo.repo.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
@Transactional
@Slf4j
public class PaymentServiceImpl implements PaymentService {
    private final AccountServiceImp accountService;
    private final PaymentRepository paymentRepository;
    @Override
    public Payment initiatePayment(Payment payment) {
        Account account = accountService.getAccountById(payment.getPaymentId());
        double newBalance = Double.parseDouble(account.getAccountBalance()) - payment.getAmount();
        account.setAccountBalance(String.valueOf(newBalance));

        accountService.updateBalance(account.getAccountId(), -payment.getAmount());
        payment.setStatus("SUCCESS");
        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPayment(String id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
