package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.LoanApplication;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.LoanApplicationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class LoanApplicationServiceImpl implements LoanApplicationService {

    private static final Logger logger = LoggerFactory.getLogger(LoanApplicationServiceImpl.class);

    @Autowired
    private LoanApplicationRepository repo;

    @Override
    public List<LoanApplication> getAllApplications() {
        logger.info("Fetching all loan applications");
        return repo.findAll();
    }

    @Override
    public LoanApplication getApplicationById(int id) {
        logger.info("Fetching loan application with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan application with ID " + id + " not found"));
    }

    @Override
    public LoanApplication createApplication(LoanApplication app) {
        logger.info("Creating loan application: {}", app);
        if (app.getAmountRequested() <= 0) {
            throw new InvalidDataException("Amount requested must be positive");
        }
        try {
            return repo.save(app);
        } catch (Exception e) {
            logger.error("Failed to create loan application: {}", e.getMessage());
            throw new OperationFailedException("Could not create loan application");
        }
    }

    @Override
    public void deleteApplication(int id) {
        logger.info("Deleting loan application with ID: {}", id);
        LoanApplication existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan application with ID " + id + " not found"));
        try {
            repo.delete(existing);
            logger.info("Loan application deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete loan application: {}", e.getMessage());
            throw new OperationFailedException("Could not delete loan application");
        }
    }
}
