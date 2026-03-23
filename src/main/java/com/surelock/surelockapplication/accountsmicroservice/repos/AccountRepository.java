package com.surelock.surelockapplication.accountsmicroservice.repos;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account,Long> {

    List<Account> getAllAccounts();

    Account findAccountById(int id);

    Account saveAccount(Account account);

    void batchInsert(List<Account> accounts);

}
