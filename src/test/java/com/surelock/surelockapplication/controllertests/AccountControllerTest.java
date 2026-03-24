package com.surelock.surelockapplication.controllertests;

import com.surelock.surelockapplication.accountsmicroservice.controllers.AccountController;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.repos.AccountRepository;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.services.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.lang.reflect.Array.get;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(controllers = AccountController.class)
//@AutoConfigureMockMvc
//@ExtendWith(SpringExtension.class)
//@ExtendWith(MockitoExtension.class)
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    AccountService accountService;

    List<Account> accounts;

    Account account;

    @BeforeEach
    void setUp() {
        account = new Account("me", "1234", new BigDecimal("100.00"), new BigDecimal("-100.00"), "Savings");
        account.setAccountNumber(1234l);
    }

        @Test
        public void shouldCreateAccount() throws Exception {
            when(accountService.addAccount(any(OpenAccountRequest.class))).thenReturn(account);

            mockMvc.perform(post("/account")
                            .content("""
                                    {"customerId": 1, 
                                    "accountName": "Savings", 
                                    "openingBalance": 100.00}
                                    """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.accountNumber").value(1234l))
                    .andExpect(jsonPath("$.accHolder").value("me"))
                    .andExpect(jsonPath("$.overdraftLimit").value(new BigDecimal("-100.0")))
                    .andExpect(status().isCreated());
//                    .andExpect(jsonPath("$.CustomerId").value(1))
//                    .andExpect(jsonPath("$.accountName").exists())
//                    .andExpect(jsonPath("$.openingBalance").value(100.00));
        }

//        @Test
//        public void shouldFindAccByAccNumber() throws Exception {
//                when(repository.findById(1).thenReturn(Optional.of(accounts.get(0))))
//                mockMvc.perform(get(urlTemplate("/accounts")))
//                        .andExpect(status().isCreated());
//        }
}
