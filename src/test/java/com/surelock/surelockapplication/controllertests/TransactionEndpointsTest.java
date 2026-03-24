package com.surelock.surelockapplication.controllertests;

import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import com.surelock.surelockapplication.transactionsmicroservice.controllers.TransactionController;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionDTO;
import com.surelock.surelockapplication.transactionsmicroservice.services.TransactionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.UUID;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@Import(TransactionController.class)
@WebMvcTest(TransactionController.class)
public class TransactionEndpointsTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    TransactionService transactionService;

    @Value("${sort_code}")
    private String SORT_CODE;

//    @Test
//    void getAllTransactionsNoHistory() {
//        try{
//
//            mockMvc.perform(get("/transaction"))
//                    .andExpect(MockMvcResultMatchers.status().isOk())
//                    .andExpect(MockMvcResultMatchers.jsonPath());
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }

    //You may never have to make a get request or need a getTransactions method in the service
    //bc the JPA would handle making that connection for you

    @Test
    void makeNewDeposit(){

        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(addedTransactionDTO.getType()).thenReturn("DEPOSIT");
        when(addedTransactionDTO.getToAccount()).thenReturn(123456789L);
        when(transactionService.addDepositToAccount(any(TransactionDTO.class))).thenReturn(addedTransactionDTO);

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                    .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":""" + SORT_CODE + """
                            ,
                            "amount":150.00
                            }
                            """)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("type").value("DEPOSIT"))
                    .andExpect(jsonPath("toAccount").value(123456789));
            verify(transactionService).addDepositToAccount(any(TransactionDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithNoAccount() {

        when(transactionService.addDepositToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("Account this money is being deposited to should not be null"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":null,
                            "toAccountSortCode":"""+ SORT_CODE + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string(containsString("Account this money is being deposited to should not be null")));

            verify(transactionService).addDepositToAccount(any(TransactionDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithNonexistentAccount() {

        when(transactionService.addDepositToAccount(any(TransactionDTO.class))).thenThrow(new AccountNonexistentException("Account this money is being deposited to does not exist"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":453254987,
                            "toAccountSortCode":""" + SORT_CODE + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound());
//                    .andExpect(content().string("Account this money is being deposited to does not exist"));

            verify(transactionService).addDepositToAccount(any(TransactionDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewTransactionWithNoContent() {
        try {
            mockMvc.perform(post("/transaction")
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithFromAccount() {
        System.out.println(SORT_CODE);

        when(transactionService.addDepositToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("This transaction should have null values for fromAccount argument"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": 789456123,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":"""+ SORT_CODE + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("This transaction should have null values for fromAccount argument"));

            verify(transactionService).addDepositToAccount(any(TransactionDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithNegativeValue() {

        when(transactionService.addDepositToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("Please make a request with a positive amount value"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":""" + SORT_CODE + """
                            ,
                            "amount":-150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("Please make a request with a positive amount value"));

            verify(transactionService).addDepositToAccount(any(TransactionDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithWrongType() {

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "TYPE",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":""" + SORT_CODE + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("This request is of an invalid type"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeDepositWithWrongSortCode() {
        when(transactionService.addDepositToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("We're not allowed to deposit into accounts from different banks"));

        try {
            mockMvc.perform(post("/transaction")
                    .content("""
                            {
                            "type": "TYPE",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":1234,
                            "amount":150.00
                            }
                            """)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("We're not allowed to deposit into accounts from different banks"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeDepositWithFromSortCodeOnly() {
        when(transactionService.addDepositToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("Account from sort code should be null"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "TYPE",
                            "fromAccount": null,
                            "fromAccountSortCode": 32487937,
                            "toAccount":123456789,
                            "toAccountSortCode":""" + SORT_CODE + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("Account from sort code should be null"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewWithdraw() {
        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(addedTransactionDTO.getType()).thenReturn("WITHDRAWAL");
        when(addedTransactionDTO.getId()).thenReturn(transactionId);
        when(addedTransactionDTO.getFromAccount()).thenReturn(123456789L);
        when(transactionService.addWithdrawToAccount(any(TransactionDTO.class))).thenReturn(addedTransactionDTO);

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "WITHDRAWAL",
                            "fromAccount": 123456789,
                            "fromAccountSortCode":""" + SORT_CODE + """
                            ,
                            "toAccount":null,
                            "toAccountSortCode":null,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("type").value("WITHDRAWAL"))
                    .andExpect(jsonPath("fromAccount").value(123456789));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewWithdrawWithMissingFromAccount() {
        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addWithdrawToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("From account must not be null"));

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "WITHDRAWAL",
                            "fromAccount": null,
                            "fromAccountSortCode":"""+ SORT_CODE + """
                            ,
                            "toAccount":null,
                            "toAccountSortCode":null,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("From account must not be null"));

            verify(transactionService).addWithdrawToAccount(any(TransactionDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewWithdrawWithMissingFromSortCode() {
        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addWithdrawToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("From account sort code must not be null"));

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "WITHDRAWAL",
                            "fromAccount": 123456789,
                            "fromAccountSortCode": null,
                            "toAccount":null,
                            "toAccountSortCode":null,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("From account must not be null"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewWithdrawWithNonexistentAccount() {
        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addWithdrawToAccount(any(TransactionDTO.class))).thenThrow(new AccountNonexistentException("This account doesn't exist in our system"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "WITHDRAWAL",
                            "fromAccount": 1234,
                            "fromAccountSortCode":"""+ SORT_CODE + """
                            ,
                            "toAccount":null,
                            "toAccountSortCode":null,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound());
//                    .andExpect(content().string("This account doesn't exist in our system"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewTransfer() {
        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(addedTransactionDTO.getType()).thenReturn("TRANSFER");
        when(addedTransactionDTO.getId()).thenReturn(transactionId);
        when(addedTransactionDTO.getFromAccount()).thenReturn(123456789L);
        when(addedTransactionDTO.getToAccount()).thenReturn(876556765L);
        when(transactionService.addTransferToAccount(any(TransactionDTO.class))).thenReturn(addedTransactionDTO);

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "TRANSFER",
                            "fromAccount": 123456789,
                            "fromAccountSortCode": """ + SORT_CODE + """
                            ,
                            "toAccount":876556765,
                            "toAccountSortCode":1234,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("type").value("TRANSFER"))
                    .andExpect(jsonPath("fromAccount").value(123456789))
                    .andExpect(jsonPath("toAccount").value(876556765));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewTransferWithoutOurSortCode() {
        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addTransferToAccount(any(TransactionDTO.class))).thenThrow(new IllegalArgumentException("Neither of the accounts are from our bank"));

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "TRANSFER",
                            "fromAccount": 123456789,
                            "fromAccountSortCode": 5678,
                            "toAccount": 876556765,
                            "toAccountSortCode": 1234,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest());
//                    .andExpect(content().string("Neither of the accounts are from our bank"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewTransferWithNonexistentAccount() {
        TransactionDTO addedTransactionDTO = mock(TransactionDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addTransferToAccount(any(TransactionDTO.class))).thenThrow(new AccountNonexistentException("The account you're trying to transfer from does not exist in our system"));

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "TRANSFER",
                            "fromAccount": 1234,
                            "fromAccountSortCode":"""+ SORT_CODE + """
                            ,
                            "toAccount": 876556765,
                            "toAccountSortCode": 1234,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound());
//                    .andExpect(content().string("The account you're trying to transfer from does not exist in our system"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
