package com.hexaware.maverickbank.repository;

import com.hexaware.maverickbank.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Integer> {
}
