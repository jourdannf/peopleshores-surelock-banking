//package com.surelock.surelockapplication.customertests;
//import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
//import com.surelock.surelockapplication.customersmicroservice.entities.CustomerDTO;
//import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
//import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;
//import com.surelock.surelockapplication.customersmicroservice.services.CustomerService;
//import com.surelock.surelockapplication.customersmicroservice.services.LocalCustomerService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import java.math.BigDecimal;
//import java.util.*;
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.when;
//
//public class CustomerServiceTest {
//    CustomerService customerService;
//    UUID id = UUID.randomUUID();
//
//    CustomerRepo customerRepo = mock(CustomerRepo.class);
//
//    @BeforeEach
//    void setUp() {
//        customerService = new LocalCustomerService(customerRepo);
//    }
//
//    @Test
//    void getCustomerTest() {
//        CustomerEntity customerEntity = new CustomerEntity(id, "Kelly", new ArrayList<>());
//        when(customerRepo.findById(id)).thenReturn(Optional.of(customerEntity));
//        CustomerDTO customerDTO = customerService.getCustomer(id);
//
//        assertEquals(id, customerDTO.getId());
//        assertEquals("Kelly", customerDTO.getFullName());
//        assertEquals(0, customerDTO.getAccounts().size());
//    }
//
//    @Test
//    void getNonExistentCustomer() {
//        when(customerRepo.findById(id)).thenReturn(Optional.empty());
//        assertThrows(NoSuchElementException.class, () -> { customerService.getCustomer(id); });
//    }
//
//    @Test
//    void createCustomer() {
//        CustomerEntity customerEntity = new CustomerEntity(id, "Kelly", new ArrayList<>());
//        when(customerRepo.saveAndFlush(any(CustomerEntity.class))).thenReturn(customerEntity); // any ()
//        CustomerDTO customer = customerService.createCustomer("Kelly");
//
//        assertEquals(id, customer.getId());
//        assertEquals("Kelly", customer.getFullName());
//        assertEquals(0, customer.getAccounts().size());
//    }
//
//    @Test
//    void createExistingCustomer() {
//        when(customerRepo.findByFullName("Kelly")).thenThrow(new RuntimeException("Customer already exists."));
//        assertThrows(RuntimeException.class, () -> customerService.createCustomer("Kelly"));
//    }
//
//    @Test
//    void createCustomerNullName() {
//        when(customerRepo.findByFullName(null)).thenThrow(new NullPointerException("Name cannot be null."));
//        assertThrows(NullPointerException.class, () -> customerService.createCustomer(null));
//    }
//
//    @Test
//    void createCustomerEmptyName() {
//        when(customerRepo.findByFullName("")).thenThrow(new IllegalArgumentException("Name cannot be empty."));
//        assertThrows(IllegalArgumentException.class, () -> customerService.createCustomer(""));
//    }
//
//    @Test
//    void deleteCustomer() {
//        Account account = new Account("Kelly", "123456789", BigDecimal.TEN, BigDecimal.ZERO, "Savings");
//        List<Account> accounts = new ArrayList<>();
//        accounts.add(account);
//
//        CustomerEntity customerEntity = new CustomerEntity(id, "Kelly", accounts);
//        when(customerRepo.findById(id)).thenReturn(Optional.of(customerEntity));
//        BigDecimal total = customerService.deleteCustomer(id);
//        assertEquals(BigDecimal.valueOf(10.0), total);
//    }
//
//    // if customer has multiple accounts
//    @Test
//    void deleteCustomerManyAccs() {
//        Account account1 = new Account("Kelly", "123456789", BigDecimal.TEN, BigDecimal.ZERO, "Savings");
//        Account account2 = new Account("Kelly", "123456789", BigDecimal.TEN, BigDecimal.ZERO, "Checking");
//        List<Account> accounts = new ArrayList<>();
//        accounts.add(account1);
//        accounts.add(account2);
//
//        CustomerEntity customerEntity = new CustomerEntity(id, "Kelly", accounts);
//        when(customerRepo.findById(id)).thenReturn(Optional.of(customerEntity));
//        BigDecimal total = customerService.deleteCustomer(id);
//        assertEquals(BigDecimal.valueOf(20.0), total);
//    }
//
//    // if customer has negative
//    @Test
//    void deleteCustomerNegVal() {
//        Account account = new Account("Kelly", "123456789", BigDecimal.valueOf(-10.0), BigDecimal.ZERO, "Savings");
//        List<Account> accounts = new ArrayList<>();
//        accounts.add(account);
//
//        CustomerEntity customerEntity = new CustomerEntity(id, "Kelly", accounts);
//        when(customerRepo.findById(id)).thenReturn(Optional.of(customerEntity));
//        assertThrows(RuntimeException.class, () -> customerService.deleteCustomer(id));
//    }
//
//    // if customer has no accounts
//    @Test
//    void deleteCustomerNoAcc() {
//        CustomerEntity customerEntity = new CustomerEntity(id, "Kelly", new ArrayList<>());
//        when(customerRepo.findById(id)).thenReturn(Optional.of(customerEntity));
//        BigDecimal total = customerService.deleteCustomer(id);
//        assertEquals(BigDecimal.valueOf(0.0), total);
//    }
//
//    // if customer doesn't exist
//    @Test
//    void deleteNonExistingCust() {
//        when(customerRepo.findById(id)).thenThrow(new NoSuchElementException("No customer exists by that ID."));
//        assertThrows(NoSuchElementException.class, () -> customerService.deleteCustomer(id));
//    }
//}
