package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Transaction;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.TransactionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TransactionServiceImpl implements TransactionService {

    private static final Logger logger = LoggerFactory.getLogger(TransactionServiceImpl.class);

    @Autowired
    private TransactionRepository repo;

    @Override
    public List<Transaction> getAllTransactions() {
        logger.info("Fetching all transactions");
        return repo.findAll();
    }

    @Override
    public Transaction getTransactionById(int id) {
        logger.info("Fetching transaction with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction with ID " + id + " not found"));
    }

    @Override
    public Transaction createTransaction(Transaction transaction) {
        logger.info("Creating new transaction: {}", transaction);
        if (transaction.getAmount() <= 0) {
            throw new InvalidDataException("Transaction amount must be positive");
        }
        if (transaction.getType() == null || transaction.getType().trim().isEmpty()) {
            throw new InvalidDataException("Transaction type is required");
        }
        try {
            return repo.save(transaction);
        } catch (Exception e) {
            logger.error("Failed to create transaction: {}", e.getMessage());
            throw new OperationFailedException("Could not create transaction");
        }
    }

    @Override
    public void deleteTransaction(int id) {
        logger.info("Deleting transaction with ID: {}", id);
        Transaction transaction = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction with ID " + id + " not found"));
        try {
            repo.delete(transaction);
            logger.info("Transaction deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete transaction: {}", e.getMessage());
            throw new OperationFailedException("Could not delete transaction");
        }
    }
}
