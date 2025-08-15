package com.hexaware.maverickbank.controller;

import com.hexaware.maverickbank.entities.LoanApplication;
import com.hexaware.maverickbank.service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loanapplications")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationService service;

    @GetMapping
    public List<LoanApplication> getAll() {
        return service.getAllApplications();
    }

    @GetMapping("/{id}")
    public LoanApplication getById(@PathVariable int id) {
        return service.getApplicationById(id);
    }

    @PostMapping
    public LoanApplication create(@RequestBody LoanApplication app) {
        return service.createApplication(app);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteApplication(id);
    }
}
