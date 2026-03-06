package com.example.client_bank.controller;

import com.example.client_bank.model.Account;
import com.example.client_bank.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable long id) {
        return accountService.getAccountById(id);
    }

    @PutMapping("/deposit/{id}")
    public Account deposit(@PathVariable long id,
                           @RequestParam double amount) {
        return accountService.deposit(id, amount);
    }

    @PutMapping("/withdraw/{id}")
    public Account withdraw(@PathVariable long id,
                            @RequestParam double amount) {
        return accountService.withdraw(id, amount);
    }

    @PutMapping("/transfer")
    public void transfer(@RequestParam long fromAccountId,
                         @RequestParam long toAccountId,
                         @RequestParam double amount) {

        accountService.transfer(fromAccountId, toAccountId, amount);
    }
}