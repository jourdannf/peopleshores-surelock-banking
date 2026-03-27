package com.surelock.surelockapplication.customersmicroservice.services;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.mappers.CustomerMapper;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.*;

@Service
@Transactional
public class LocalCustomerService implements CustomerService {
    @Autowired
    private final CustomerRepo customerRepo;

    public LocalCustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override
    public CustomerDTO getCustomer(UUID id) {
        Optional<CustomerEntity> optionalCustomer = customerRepo.findById(id);
        if (optionalCustomer.isPresent()) {
            return CustomerMapper.instance.customerEntityToCustomerDTO(optionalCustomer.get()); // unwrap
        }
        else {
            throw new NoSuchElementException("NO CUSTOMER PRESENT WITH ID = " + id);
        }
    }

    @Override
    public CustomerDTO createCustomer(String name) {
        if (customerRepo.findByFullName(name).isPresent()) {
            throw new RuntimeException("Customer already exists.");
        }

        CustomerEntity customerEntity = new CustomerEntity(null, name, new ArrayList<Account>());
        CustomerEntity savedCustomerEntity = customerRepo.saveAndFlush(customerEntity);
        CustomerDTO customerDTO = CustomerMapper.instance.customerEntityToCustomerDTO(savedCustomerEntity);
        if (customerDTO != null) {
            return customerDTO;
        }
        else {
            throw new RuntimeException("Something in the server went wrong. Customer wasn't saved");
        }
    }

    @Override
    public BigDecimal deleteCustomer(UUID id) {
        Optional<CustomerEntity> optionalCustomer = customerRepo.findById(id);
        BigDecimal total = BigDecimal.valueOf(0.00);

        if (optionalCustomer.isPresent()) {
            List<Account> accounts = optionalCustomer.get().getAccounts();
            for (Account account : accounts) {
                BigDecimal balance = account.getBalance();
                if (balance.signum() == 1) {
                    total = total.add(balance);
                }
                else {
                    throw new RuntimeException("Customer cannot close their account(s) because of a negative balance.");
                }
            }
        }
        else {
            throw new NoSuchElementException("NO CUSTOMER PRESENT WITH ID = " + id);
        }

        customerRepo.delete(optionalCustomer.get());
        return total;
    }
}
