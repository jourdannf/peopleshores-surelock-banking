package com.surelock.surelockapplication.customersmicroservice.services;
import com.surelock.surelockapplication.accountsmicroservice.entities.Account;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface CustomerService {
    List<Account> retrieveAllAccounts();
}
