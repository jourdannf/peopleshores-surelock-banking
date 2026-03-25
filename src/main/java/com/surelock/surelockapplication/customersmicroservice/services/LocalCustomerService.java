package com.surelock.surelockapplication.customersmicroservice.services;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.mappers.CustomerMapper;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class LocalCustomerService implements CustomerService {
    private final CustomerRepo customerRepo;

    public LocalCustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override
    public CustomerDTO getCustomerDTO(UUID id) { // use mapp
        Optional<CustomerEntity> optionalCustomer = customerRepo.findById(id);
        optionalCustomer.get().getAccounts().get(0).getBalance(); // back from repo
//        return Optional.of(customerRepo.findById(id).orElseThrow(
//                () -> new NoSuchElementException("NO CUSTOMER PRESENT WITH ID = " + id)));
        if (optionalCustomer.isPresent()) {
            // unwrap: optionalCustomer.get()
            return CustomerMapper.instance.customerEntityToCustomerDTO(optionalCustomer.get());
        }
        else {
            throw new NoSuchElementException("NO CUSTOMER PRESENT WITH ID = " + id);
        }
    }

    @Override
    public CustomerDTO createCustomer(String name) {
        return null;
    }

    @Override
    public BigDecimal deleteCustomer(UUID id) {
        // runtime => doesn't count
        // controller => if there's exception from service, then no value shown => bubble up to try-catch
        return null;
    }
}
