package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Transaction;
import java.util.List;

public interface TransactionService {
    List<Transaction> getAllTransactions();
    Transaction getTransactionById(int id);
    Transaction createTransaction(Transaction transaction);
    void deleteTransaction(int id);
}
