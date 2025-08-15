package com.hexaware.maverickbank.dto;

import jakarta.validation.constraints.*;
import java.sql.Timestamp;

public class TransactionDTO {

    private int transactionId;

    @NotNull(message = "Account ID is required")
    private Integer accountId;

    @NotBlank(message = "Transaction type is required")
    @Pattern(regexp = "Credit|Debit", message = "Type must be either 'Credit' or 'Debit'")
    private String type;

    @Positive(message = "Amount must be greater than 0")
    private double amount;

    @NotNull(message = "Timestamp is required")
    private Timestamp timestamp;

    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public Integer getAccountId() {
		return accountId;
	}

	public void setAccountId(Integer accountId) {
		this.accountId = accountId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

    
}
