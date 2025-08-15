package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Branch;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.BranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class BranchServiceImpl implements BranchService {

    private static final Logger logger = LoggerFactory.getLogger(BranchServiceImpl.class);

    @Autowired
    private BranchRepository repo;

    @Override
    public List<Branch> getAllBranches() {
        logger.info("Fetching all branches");
        return repo.findAll();
    }

    @Override
    public Branch getBranchById(int id) {
        logger.info("Fetching branch with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch with ID " + id + " not found"));
    }

    @Override
    public Branch createBranch(Branch branch) {
        logger.info("Creating new branch: {}", branch);
        if (branch.getBranchName() == null || branch.getBranchName().isEmpty()) {
            throw new InvalidDataException("Branch name is required");
        }
        try {
            return repo.save(branch);
        } catch (Exception e) {
            logger.error("Failed to create branch: {}", e.getMessage());
            throw new OperationFailedException("Could not create branch");
        }
    }

    @Override
    public void deleteBranch(int id) {
        logger.info("Deleting branch with ID: {}", id);
        Branch existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Branch with ID " + id + " not found"));
        try {
            repo.delete(existing);
            logger.info("Branch deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete branch: {}", e.getMessage());
            throw new OperationFailedException("Could not delete branch");
        }
    }
}
