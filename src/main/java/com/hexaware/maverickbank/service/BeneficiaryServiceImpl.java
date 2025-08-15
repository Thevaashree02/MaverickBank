package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Beneficiary;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.BeneficiaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

    private static final Logger logger = LoggerFactory.getLogger(BeneficiaryServiceImpl.class);

    @Autowired
    private BeneficiaryRepository repo;

    @Override
    public List<Beneficiary> getAllBeneficiaries() {
        logger.info("Fetching all beneficiaries");
        return repo.findAll();
    }

    @Override
    public Beneficiary getBeneficiaryById(int id) {
        logger.info("Fetching beneficiary with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Beneficiary with ID " + id + " not found"));
    }

    @Override
    public Beneficiary createBeneficiary(Beneficiary beneficiary) {
        logger.info("Creating new beneficiary: {}", beneficiary);
        if (beneficiary.getAccountNumber() == null || beneficiary.getAccountNumber().isEmpty()) {
            throw new InvalidDataException("Account number is required for beneficiary");
        }
        try {
            return repo.save(beneficiary);
        } catch (Exception e) {
            logger.error("Failed to create beneficiary: {}", e.getMessage());
            throw new OperationFailedException("Could not create beneficiary");
        }
    }

    @Override
    public void deleteBeneficiary(int id) {
        logger.info("Deleting beneficiary with ID: {}", id);
        Beneficiary existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Beneficiary with ID " + id + " not found"));
        try {
            repo.delete(existing);
            logger.info("Beneficiary deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete beneficiary: {}", e.getMessage());
            throw new OperationFailedException("Could not delete beneficiary");
        }
    }
}
