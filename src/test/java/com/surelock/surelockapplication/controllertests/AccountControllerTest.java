package com.surelock.surelockapplication.controllertests;

import com.surelock.surelockapplication.accountsmicroservice.controllers.AccountController;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import com.surelock.surelockapplication.accountsmicroservice.requests.OpenAccountRequest;
import com.surelock.surelockapplication.accountsmicroservice.response.AccountResponse;
import com.surelock.surelockapplication.accountsmicroservice.services.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.yaml.snakeyaml.nodes.Tag.STR;


@WebMvcTest(controllers = AccountController.class)
//@AutoConfigureMockMvc
//@ExtendWith(SpringExtension.class)
//@ExtendWith(MockitoExtension.class)
public class AccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    AccountService accountService;

    List<AccountResponse> accounts;

    AccountResponse account;
    AccountResponse account1;

    UUID id;


    @BeforeEach
    void setUp() {
//

        account = new AccountResponse(543410697, "Savings", new BigDecimal("100.0"),new BigDecimal("100.0"),id);
        account1 = new AccountResponse(543410697, "My Checking Acc", new BigDecimal("100.0"),new BigDecimal("100.0"),id);
        account.setAccountNumber(1234L);
        account1.setAccountNumber(5678L);
        accounts = new ArrayList<>();
        accounts.add(account);
        accounts.add(account1);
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
                    .andExpect(jsonPath("$.accountName").value("Savings"))
                    .andExpect(jsonPath("$.balance").value(new BigDecimal("100.0")))
                    .andExpect(status().isCreated());

        }

//        @Test
//        public void shouldFindAccByAccNumber() throws Exception {
//                when(accountService.findByAccountNumber(1234L)).thenReturn(Optional.of(accounts.get(0)));
//
//                var json = """
//                        {
//                               "number": 999999999,
//                                "sortCode": 1234,
//                                "name": "Savings",
//                                "openingBalance": 100.00,
//                                "transactions": [ ],
//                                "balance": 100.00,
//                                "customer": 1
//                        }
//                        """;
//
//                mockMvc.perform(get("/accounts/{accountNumber}")
//                        .andExpect(content().json(json)));
//        }

    @Test
    public void shouldFindAccByValidAccNumber() throws Exception {
        when(accountService.findByAccountNumber(1234L))
                .thenReturn(Optional.of(account));

        var expectedJson = """
        {     
            "accountNumber": 1234,       
            "accountName": "Savings",
            "openingBalance": 100.00,
            "balance": 100.00,
            "customerId": 1,
            "sortCode": 543410697,
            "transactions": null
        }
        """;

        mockMvc.perform(get("/account/1234")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedJson));
    }


    @Test
    public void shouldReturnErrorWhenAccountNotValid() throws Exception {

        when(accountService.findByAccountNumber(12345L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/accounts/12345"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void shouldDeleteAccountByAccountNumber() throws Exception {
        when(accountService.deleteByAccountNumber(1234L)).thenReturn(account.getBalance());

        mockMvc.perform(delete("/account/1234"))
                .andExpect(status().isNoContent())
                .andExpect(content().json("""
                        {"balance": 100.00}
                        """));


    }

}

