package com.example.demo.controller;

import com.example.demo.entity.Account;
import com.example.demo.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
private final AccountService accountService;

@GetMapping("/{id}")
public Account getAccount(@PathVariable String id) {
    return accountService.getAccountById(id);
}

@GetMapping
public List<Account> getAllAccounts() {
    return accountService.getAllAccounts();
}

@PostMapping
public Account createAccount(@RequestBody Account account) {
    return accountService.createAccount(account);
}

@PutMapping("/{id}/balance")
public Account updateBalance(@PathVariable String id, @RequestParam double amount) {
    return accountService.updateBalance(id, amount);
}
}