package com.surelock.surelockapplication.transactionsmicroservice.repos;



import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
//    List<Transaction> getAllTransactionsByAccount(UUID id);

}
