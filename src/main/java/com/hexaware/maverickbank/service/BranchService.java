package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Branch;
import java.util.List;

public interface BranchService {
    List<Branch> getAllBranches();
    Branch getBranchById(int id);
    Branch createBranch(Branch branch);
    void deleteBranch(int id);
}
