package com.surelock.surelockapplication.transactionsmicroservice.repos;



import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
//    List<Transaction> getAllTransactionsByAccount(UUID id);

}
