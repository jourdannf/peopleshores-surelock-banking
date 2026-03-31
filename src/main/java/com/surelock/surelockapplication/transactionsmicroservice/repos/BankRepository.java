package com.surelock.surelockapplication.transactionsmicroservice.repos;

import com.surelock.surelockapplication.transactionsmicroservice.entitites.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankRepository extends JpaRepository<Bank, Integer> {
}
