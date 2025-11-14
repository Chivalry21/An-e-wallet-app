package com.example.demo.service;

import com.example.demo.entity.Account;

import java.util.Optional;

public interface AccountService {
    Account createAccount(Account account);
    Optional<Account> getAccountById(String accountId);
    void updateBalance(String accountId, double amount);


}
