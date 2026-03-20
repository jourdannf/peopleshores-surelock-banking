package com.surelock.surelockapplication.customersmicroservice.repos;
import com.surelock.surelockapplication.customersmicroservice.entitites.Customer;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LocalCustomerRepo implements CustomerRepo{
    @Override
    public List<Customer> getAllAccounts() {
        return List.of();
    }

    @Override
    public Customer findAccountById(int id) {
        return null;
    }

    @Override
    public void saveAccount(String account) {

    }
}
