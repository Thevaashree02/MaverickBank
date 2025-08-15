package com.hexaware.maverickbank.controller;

import com.hexaware.maverickbank.entities.Beneficiary;
import com.hexaware.maverickbank.service.BeneficiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    @Autowired
    private BeneficiaryService service;

    @GetMapping
    public List<Beneficiary> getAll() {
        return service.getAllBeneficiaries();
    }

    @GetMapping("/{id}")
    public Beneficiary getById(@PathVariable int id) {
        return service.getBeneficiaryById(id);
    }

    @PostMapping
    public Beneficiary create(@RequestBody Beneficiary beneficiary) {
        return service.createBeneficiary(beneficiary);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteBeneficiary(id);
    }
}
