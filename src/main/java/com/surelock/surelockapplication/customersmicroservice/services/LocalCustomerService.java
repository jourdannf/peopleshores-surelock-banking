package com.surelock.surelockapplication.customersmicroservice.services;

import com.surelock.surelockapplication.accountsmicroservice.services.AccountService;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class LocalCustomerService implements AccountService {
    private final CustomerRepo customerRepo;
    Logger logger = LoggerFactory.getLogger(LocalCustomerService.class);

    public LocalCustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override // NOTE: this pulled the List<CustomerEntity> retrieveAllAccounts() into AccountService
    public List<CustomerEntity> retrieveAllAccounts() {
        logger.info("Some business logic info here...");
        return customerRepo.findAll();
    }
}
