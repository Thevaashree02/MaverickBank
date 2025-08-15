package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Loan;
import java.util.List;

public interface LoanService {
    List<Loan> getAllLoans();
    Loan getLoanById(int id);
    Loan createLoan(Loan loan);
    void deleteLoan(int id);
}
