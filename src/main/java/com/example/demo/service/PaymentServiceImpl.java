package com.example.demo.service;

import com.example.demo.config.NotificationPublisher;
import com.example.demo.model.PaymentResponse;
import com.example.demo.model.TransferRequest;
import com.example.demo.entity.Account;
import com.example.demo.entity.Payment;
import com.example.demo.repo.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final AccountService accountService;
    private final PaymentRepository paymentRepository;
    private final NotificationPublisher notificationService;

    @Override
    public PaymentResponse transfer(TransferRequest request) {

        Account account = accountService.getAccountById(request.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (account.getAccountBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient funds");
        }

        accountService.updateBalance(account.getAccountId(), -request.getAmount());

        Payment payment = new Payment();
        payment.setPaymentId(request.getPaymentId());
        payment.setAccountId(account.getAccountId());
        payment.setAmount(request.getAmount());
        payment.setStatus("SUCCESS");

        paymentRepository.save(payment);
        notificationService.sendNotification("Payment of " + payment.getAmount() + " completed!", account.getAccountId());
        return new PaymentResponse(payment.getPaymentId(), payment.getAmount(), payment.getStatus());
    }

    @Override
    public PaymentResponse getPayment(String paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return new PaymentResponse(payment.getPaymentId(), payment.getAmount(), payment.getStatus());
    }
}
