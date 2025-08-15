package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.LoanApplication;
import java.util.List;

public interface LoanApplicationService {
    List<LoanApplication> getAllApplications();
    LoanApplication getApplicationById(int id);
    LoanApplication createApplication(LoanApplication app);
    void deleteApplication(int id);
}
