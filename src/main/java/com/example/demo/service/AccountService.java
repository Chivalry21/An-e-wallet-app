package com.example.demo.service;

import com.example.demo.entity.Account;
import com.example.demo.entity.Payment;

import java.util.List;

public interface AccountService {
    Account createAccount(Account account);
    List<Account> getAllAccounts();
    Account getAccountById(String accountId);
    Account updateBalance(String accountId, double amount);
    //Payment makePayment(Payment payment);
}
