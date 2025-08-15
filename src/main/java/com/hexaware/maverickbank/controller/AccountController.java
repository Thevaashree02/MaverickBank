package com.hexaware.maverickbank.controller;

import com.hexaware.maverickbank.entities.Account;
import com.hexaware.maverickbank.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @GetMapping
    public List<Account> getAll() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Account getById(@PathVariable int id) {
        return accountService.getAccountById(id);
    }

    @PostMapping
    public Account create(@RequestBody Account account) {
        return accountService.createAccount(account);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        accountService.deleteAccount(id);
    }
}
