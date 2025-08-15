package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Account;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class AccountServiceImpl implements AccountService {

    private static final Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);

    @Autowired
    private AccountRepository repo;

    @Override
    public List<Account> getAllAccounts() {
        logger.info("Fetching all accounts");
        return repo.findAll();
    }

    @Override
    public Account getAccountById(int id) {
        logger.info("Fetching account with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account with ID " + id + " not found"));
    }

    @Override
    public Account createAccount(Account account) {
        logger.info("Creating new account: {}", account);
        if (account.getAccountNumber() == null || account.getAccountNumber().isEmpty()) {
            throw new InvalidDataException("Account number must not be empty");
        }
        try {
            return repo.save(account);
        } catch (Exception e) {
            logger.error("Error while creating account: {}", e.getMessage());
            throw new OperationFailedException("Failed to create account");
        }
    }

    @Override
    public void deleteAccount(int id) {
        logger.info("Deleting account with ID: {}", id);
        Account existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account with ID " + id + " not found"));
        try {
            repo.delete(existing);
            logger.info("Account deleted successfully");
        } catch (Exception e) {
            logger.error("Error deleting account: {}", e.getMessage());
            throw new OperationFailedException("Failed to delete account");
        }
    }
}
