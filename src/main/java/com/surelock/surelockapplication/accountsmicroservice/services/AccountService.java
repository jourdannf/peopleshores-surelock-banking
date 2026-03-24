package com.surelock.surelockapplication.accountsmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;

import java.util.List;

public interface AccountService {
    List<Account> findAll();

    Account findById(Long id);

    void  deleteById(Long id);

    Account addAccount(OpenAccountRequest request);
}
