package com.hexaware.maverickbank.controller;

import com.hexaware.maverickbank.entities.Loan;
import com.hexaware.maverickbank.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private LoanService service;

    @GetMapping
    public List<Loan> getAll() {
        return service.getAllLoans();
    }

    @GetMapping("/{id}")
    public Loan getById(@PathVariable int id) {
        return service.getLoanById(id);
    }

    @PostMapping
    public Loan create(@RequestBody Loan loan) {
        return service.createLoan(loan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteLoan(id);
    }
}
