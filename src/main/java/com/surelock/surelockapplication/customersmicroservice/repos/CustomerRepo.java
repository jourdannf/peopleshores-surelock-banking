package com.surelock.surelockapplication.customersmicroservice.repos;
import com.surelock.surelockapplication.customersmicroservice.entitites.Customer;
import java.util.List;

public interface CustomerRepo {
    List<Customer> getAllAccounts();
    Customer findAccountById(int id);
    void saveAccount(String account); // TO-DO: should be Account type
}
