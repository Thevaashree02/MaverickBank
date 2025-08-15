package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Loan;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class LoanServiceImpl implements LoanService {

    private static final Logger logger = LoggerFactory.getLogger(LoanServiceImpl.class);

    @Autowired
    private LoanRepository repo;

    @Override
    public List<Loan> getAllLoans() {
        logger.info("Fetching all loans");
        return repo.findAll();
    }

    @Override
    public Loan getLoanById(int id) {
        logger.info("Fetching loan with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan with ID " + id + " not found"));
    }

    @Override
    public Loan createLoan(Loan loan) {
        logger.info("Creating new loan: {}", loan);
        if (loan.getLoanType() == null || loan.getLoanType().isBlank()) {
            throw new InvalidDataException("Loan type is required");
        }
        try {
            return repo.save(loan);
        } catch (Exception e) {
            logger.error("Failed to create loan: {}", e.getMessage());
            throw new OperationFailedException("Could not create loan");
        }
    }

    @Override
    public void deleteLoan(int id) {
        logger.info("Deleting loan with ID: {}", id);
        Loan existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan with ID " + id + " not found"));
        try {
            repo.delete(existing);
            logger.info("Loan deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete loan: {}", e.getMessage());
            throw new OperationFailedException("Could not delete loan");
        }
    }
}
