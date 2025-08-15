package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Beneficiary;
import java.util.List;

public interface BeneficiaryService {
    List<Beneficiary> getAllBeneficiaries();
    Beneficiary getBeneficiaryById(int id);
    Beneficiary createBeneficiary(Beneficiary beneficiary);
    void deleteBeneficiary(int id);
}
