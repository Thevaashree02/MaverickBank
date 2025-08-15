package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Account;
import java.util.List;

public interface AccountService {
    List<Account> getAllAccounts();
    Account getAccountById(int id);
    Account createAccount(Account account);
    void deleteAccount(int id);
}
