package com.surelock.surelockapplication.servicetests;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;
import com.surelock.surelockapplication.accountsmicroservice.services.LocalAccountService;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Autowired
    @InjectMocks
    private LocalAccountService accountService;

    @Mock
    private CustomerRepo customerRepo;


    UUID id = UUID.randomUUID();


    @Test
    void findAll_ShouldReturnList() {
        when(accountRepository.findAll()).thenReturn(List.of(new Account()));

        List<Account> result = accountService.findAll();

        assertFalse(result.isEmpty());
        assertThat(result).isEqualTo(List.of(new Account()));
        verify(accountRepository).findAll();
    }


    @Test
    void findByAccountNumber_ShouldReturnOptionalResponse() {
        Long accNum = 1234L;
        Account mockAccount = new Account();
        mockAccount.setAccountNumber(accNum);

        when(accountRepository.findById(accNum)).thenReturn(Optional.of(mockAccount));

        AccountResponse result = accountService.findByAccountNumber(accNum);

        assertNotNull(result);
        assertEquals(accNum, result.getAccountNumber());
        assertEquals(mockAccount.getAccountNumber(), result.getAccountNumber());

        verify(accountRepository).findById(accNum);
//        verify(accountRepository, atLeastOnce()).findById(accNum);

    }


//    @Test
//    void deleteByAccountNumber_ShouldReturnRemainingBalance() {
//        Account mockAccount = new Account();
//        mockAccount.setAccountNumber(1234L);
//        mockAccount.setBalance(new BigDecimal(200));
//        when(accountRepository.delete(mockAccount)).thenReturn(Optional<Account>.isEmpty)
//
//        BigDecimal result = accountService.deleteByAccountNumber(accNum);
//
//
//        assertEquals(expectedBalance, result);
//        verify(accountRepository, times(1)).deleteAndGetBalance(accNum);
//    }

        @Test
        void deleteByAccountNumber_WhenAccountExists_ReturnsBalanceAndDeletes() {
            Long accNum = 1234L;
            BigDecimal expectedBalance = new BigDecimal("1500.00");
            Account account = new Account();
            account.setAccountNumber(accNum);
            account.setBalance(expectedBalance);

            when(accountRepository.findById(accNum)).thenReturn(Optional.of(account));

            BigDecimal result = accountService.deleteByAccountNumber(accNum);

            assertEquals(expectedBalance, result, "Should return the correct balance");
            verify(accountRepository, times(1)).delete(account);
    }

    @Test
    void deleteByAccountNumber_WhenAccountNotFound_ReturnsZero() {
        Long accNum = 999L;
        when(accountRepository.findById(accNum)).thenReturn(Optional.empty());

        BigDecimal result = accountService.deleteByAccountNumber(accNum);

        assertEquals(BigDecimal.ZERO, result, "Should return zero for missing accounts");
        verify(accountRepository, never()).delete(any());
    }


//    @Test
//    void addAccount_ShouldReturnResponse() {
//        OpenAccountRequest request = new OpenAccountRequest();
//        request.setCustomerId(id);
//
//        CustomerEntity mockCustomer = new CustomerEntity();
//        mockCustomer.setId(id);
//
//        Account savedEntity = new Account();
//        savedEntity.setCustomerId(id);
////        savedEntity.setCustomerId(mockCustomer.getId());
//
//        when(customerRepo.findById(id)).thenReturn(Optional.of(mockCustomer));
//        when(accountRepository.save(any(Account.class))).thenReturn(savedEntity);
//
//        AccountResponse response = accountService.addAccount(request);
//
//        assertNotNull(response);
////        assertEquals(id, response.getCustomerId());
////        verify(customerRepo).findById(id);
//        verify(accountRepository).save(any(Account.class));
//    }

    @Test
    void shouldCreateAccountSuccessfully() {
        OpenAccountRequest request = new OpenAccountRequest(id, "John Doe", BigDecimal.valueOf(100.00) );
        CustomerEntity customer = new CustomerEntity();
        customer.setId(id);

        Account savedAccount = new Account();
        savedAccount.setAccountNumber(909009013L);
        savedAccount.setSortCode(543410697);


        when(customerRepo.findById(id)).thenReturn(Optional.of(customer));
//        when(mapper.toEntity(request)).thenReturn(accountEntity);
        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);
//        when(mapper.toResponse(savedAccount)).thenReturn(new AccountResponse());

        AccountResponse response = accountService.addAccount(request);

        assertNotNull(response);
//        assertEquals(909009013L, response.getAccountNumber());
        assertEquals(543410697,response.getSortCode());
        assertEquals(909009013L, response.getAccountNumber());
        verify(accountRepository).save(any(Account.class));
    }


}


