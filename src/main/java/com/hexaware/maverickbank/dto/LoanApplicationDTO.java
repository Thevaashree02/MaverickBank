package com.hexaware.maverickbank.dto;

import jakarta.validation.constraints.*;
import java.util.Date;

public class LoanApplicationDTO {

    private int loanAppId;

    @NotNull(message = "Customer ID is required")
    private Integer customerId;

    @NotNull(message = "Loan ID is required")
    private Integer loanId;

    @NotNull(message = "Employee ID is required")
    private Integer employeeId;

    @Positive(message = "Amount requested must be positive")
    private double amountRequested;

    @NotBlank(message = "Purpose is required")
    @Size(max = 100, message = "Purpose must not exceed 100 characters")
    private String purpose;

    @NotBlank(message = "Status is required")
    @Size(max = 20, message = "Status must not exceed 20 characters")
    private String status;

    @NotNull(message = "Applied date is required")
    private Date appliedDate;

	public int getLoanAppId() {
		return loanAppId;
	}

	public void setLoanAppId(int loanAppId) {
		this.loanAppId = loanAppId;
	}

	public Integer getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	public Integer getLoanId() {
		return loanId;
	}

	public void setLoanId(Integer loanId) {
		this.loanId = loanId;
	}

	public Integer getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Integer employeeId) {
		this.employeeId = employeeId;
	}

	public double getAmountRequested() {
		return amountRequested;
	}

	public void setAmountRequested(double amountRequested) {
		this.amountRequested = amountRequested;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getAppliedDate() {
		return appliedDate;
	}

	public void setAppliedDate(Date appliedDate) {
		this.appliedDate = appliedDate;
	}

    
}
