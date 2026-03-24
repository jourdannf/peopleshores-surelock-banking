package com.surelock.surelockapplication.accountsmicroservice.services;

import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;

import java.util.List;

public interface AccountService {
    List<CustomerEntity> retrieveAllAccounts();
}
