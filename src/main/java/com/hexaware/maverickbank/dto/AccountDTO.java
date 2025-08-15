package com.hexaware.maverickbank.dto;

import jakarta.validation.constraints.*;
import java.sql.Date;

public class AccountDTO {

    private int accountId;

    @NotNull(message = "Customer ID is required")
    private int customerId;

    @NotNull(message = "Branch ID is required")
    private int branchId;

    @NotBlank(message = "Account type is required")
    @Pattern(regexp = "^(Savings|Current|Fixed Deposit)$", message = "Account type must be Savings, Current, or Fixed Deposit")
    private String accountType;

    @NotBlank(message = "Account number is required")
    @Pattern(regexp = "^\\d{10,18}$", message = "Account number must be between 10 to 18 digits")
    private String accountNumber;

    @PositiveOrZero(message = "Balance must be zero or positive")
    private double balance;

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "^(Active|Inactive|Closed)$", message = "Status must be Active, Inactive, or Closed")
    private String status;

    @NotNull(message = "Opened date is required")
    private Date openedDate;

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getBranchId() {
		return branchId;
	}

	public void setBranchId(int branchId) {
		this.branchId = branchId;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getOpenedDate() {
		return openedDate;
	}

	public void setOpenedDate(Date openedDate) {
		this.openedDate = openedDate;
	}

    
}
