package com.hexaware.maverickbank.dto;

import jakarta.validation.constraints.*;

public class LoanDTO {

    private int loanId;

    @NotBlank(message = "Loan type is required")
    @Size(max = 50, message = "Loan type must not exceed 50 characters")
    private String loanType;

    @Positive(message = "Interest rate must be positive")
    private double interestRate;

    @Min(value = 1, message = "Duration must be at least 1 month")
    private int durationMonths;

	public int getLoanId() {
		return loanId;
	}

	public void setLoanId(int loanId) {
		this.loanId = loanId;
	}

	public String getLoanType() {
		return loanType;
	}

	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}

	public int getDurationMonths() {
		return durationMonths;
	}

	public void setDurationMonths(int durationMonths) {
		this.durationMonths = durationMonths;
	}

    
}
