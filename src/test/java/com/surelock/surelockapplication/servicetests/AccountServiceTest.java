package com.surelock.surelockapplication.servicetests;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountMapper;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;
import com.surelock.surelockapplication.accountsmicroservice.services.LocalAccountService;
import com.surelock.surelockapplication.customersmicroservice.entities.CustomerEntity;
import com.surelock.surelockapplication.customersmicroservice.repos.CustomerRepo;

import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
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

    private AccountMapper mapper = Mappers.getMapper(AccountMapper.class);



    private UUID id;

    @BeforeEach
    void setUp() {
        accountService = new LocalAccountService(accountRepository, customerRepo, mapper);
        id = UUID.randomUUID();
    }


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
    void deleteByAccountNumber_WhenAccountNotFound_ThrowsException() {
        Long accNum = 999L;
        when(accountRepository.findById(accNum)).thenReturn(Optional.empty());

//        BigDecimal result = accountService.deleteByAccountNumber(accNum);

        assertThrows(AccountNonexistentException.class, () -> accountService.deleteByAccountNumber(accNum));
        verify(accountRepository, never()).delete(any());
    }



    @Test
    void shouldCreateAccountSuccessfully() {
        OpenAccountRequest request =
                new OpenAccountRequest(id, "My Savings", BigDecimal.valueOf(100.00));

        CustomerEntity customer = new CustomerEntity();
        customer.setId(id);

        Account savedAccount = new Account();
        savedAccount.setAccountNumber(909009013L);
        savedAccount.setSortCode(543410697);
        savedAccount.setAccountName("My Savings");
        savedAccount.setOpeningBalance(BigDecimal.valueOf(100.00));
        savedAccount.setBalance(BigDecimal.valueOf(100.00));
        savedAccount.setCustomerId(id);

        when(customerRepo.findById(id)).thenReturn(Optional.of(customer));
        when(accountRepository.save(any(Account.class))).thenReturn(savedAccount);

        AccountResponse response = accountService.addAccount(request);

        assertNotNull(response);
        assertEquals(543410697, response.getSortCode());
        assertEquals(909009013L, response.getAccountNumber());
        assertEquals("My Savings", response.getAccountName());
        assertEquals(BigDecimal.valueOf(100.00), response.getOpeningBalance());
        assertEquals(BigDecimal.valueOf(100.00), response.getBalance());
        assertEquals(id, response.getCustomerId());

        verify(accountRepository).save(any(Account.class));
    }
}




