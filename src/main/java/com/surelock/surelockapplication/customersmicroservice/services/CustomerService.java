package com.surelock.surelockapplication.customersmicroservice.services;
import org.springframework.stereotype.Service;

@Service
public interface CustomerService {
    List<Account> retrieveAllAccounts();
}
