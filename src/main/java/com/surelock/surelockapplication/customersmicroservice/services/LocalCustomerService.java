package com.surelock.surelockapplication.customersmicroservice.services;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;
import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

public class LocalCustomerService implements CustomerService {
    private final CustomerRepo customerRepo;

    public LocalCustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override
    public Optional<CustomerEntity> getCustomer(UUID id) {
        // unwrap optional here
        // return or throw error
        return customerRepo.findById(id);
//        return null;
    }

    @Override
    public CustomerDTO createCustomer(String name) {
        return null;
    }

    @Override
    public BigDecimal deleteCustomer(UUID id) {
        return null;
    }
}
