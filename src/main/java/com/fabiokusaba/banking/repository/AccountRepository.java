package com.fabiokusaba.banking.repository;

import com.fabiokusaba.banking.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
