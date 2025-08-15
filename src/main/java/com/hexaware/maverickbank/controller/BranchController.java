package com.hexaware.maverickbank.controller;

import com.hexaware.maverickbank.entities.Branch;
import com.hexaware.maverickbank.service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/branches")
public class BranchController {

    @Autowired
    private BranchService service;

    @GetMapping
    public List<Branch> getAll() {
        return service.getAllBranches();
    }

    @GetMapping("/{id}")
    public Branch getById(@PathVariable int id) {
        return service.getBranchById(id);
    }

    @PostMapping
    public Branch create(@RequestBody Branch branch) {
        return service.createBranch(branch);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteBranch(id);
    }
}
