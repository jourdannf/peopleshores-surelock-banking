package com.surelock.surelockapplication.controllertests;

import com.surelock.surelockapplication.exceptions.AccountNonexistentException;
import com.surelock.surelockapplication.transactionsmicroservice.controllers.TransactionController;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionReqDTO;
import com.surelock.surelockapplication.transactionsmicroservice.dtos.TransactionRespDTO;
import com.surelock.surelockapplication.transactionsmicroservice.services.TransactionService;
import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.UUID;

import static org.hamcrest.Matchers.*;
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

    Dotenv dotenv = Dotenv.configure().load();
    private final String sortCode = dotenv.get("SORT_CODE");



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

        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(addedTransactionRespDTO.getType()).thenReturn("DEPOSIT");
        when(addedTransactionRespDTO.getToAccount()).thenReturn(123456789L);
        when(transactionService.addDepositToAccount(any(TransactionReqDTO.class))).thenReturn(addedTransactionRespDTO);

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                    .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":""" + sortCode + """
                            ,
                            "amount":150.00
                            }
                            """)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("type").value("DEPOSIT"))
                    .andExpect(jsonPath("toAccount").value(123456789));
            verify(transactionService).addDepositToAccount(any(TransactionReqDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithNoAccount() {

        when(transactionService.addDepositToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("Account this money is being deposited to should not be null"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":null,
                            "toAccountSortCode":"""+ sortCode + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason(containsString("Account this money is being deposited to should not be null")));

            verify(transactionService).addDepositToAccount(any(TransactionReqDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithNonexistentAccount() {

        when(transactionService.addDepositToAccount(any(TransactionReqDTO.class))).thenThrow(new AccountNonexistentException("Account this money is being deposited to does not exist"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":453254987,
                            "toAccountSortCode":""" + sortCode + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound())
                    .andExpect(status().reason("Account this money is being deposited to does not exist"));

            verify(transactionService).addDepositToAccount(any(TransactionReqDTO.class));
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
        System.out.println(sortCode);

        when(transactionService.addDepositToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("This transaction should have null values for fromAccount argument"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": 789456123,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":"""+ sortCode + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("This transaction should have null values for fromAccount argument"));

            verify(transactionService).addDepositToAccount(any(TransactionReqDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewDepositWithNegativeValue() {

        when(transactionService.addDepositToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("Please make a request with a positive amount value"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":""" + sortCode + """
                            ,
                            "amount":-150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("Please make a request with a positive amount value"));

            verify(transactionService).addDepositToAccount(any(TransactionReqDTO.class));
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
                            "toAccountSortCode":""" + sortCode + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("This request is of an invalid type"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeDepositWithWrongSortCode() {
        when(transactionService.addDepositToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("We're not allowed to deposit into accounts from different banks"));

        try {
            mockMvc.perform(post("/transaction")
                    .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": null,
                            "toAccount":123456789,
                            "toAccountSortCode":1234,
                            "amount":150.00
                            }
                            """)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("We're not allowed to deposit into accounts from different banks"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeDepositWithFromSortCodeOnly() {
        when(transactionService.addDepositToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("Account from sort code should be null"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "DEPOSIT",
                            "fromAccount": null,
                            "fromAccountSortCode": 32487937,
                            "toAccount":123456789,
                            "toAccountSortCode":""" + sortCode + """
                            ,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("Account from sort code should be null"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewWithdraw() {
        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(addedTransactionRespDTO.getType()).thenReturn("WITHDRAWAL");
        when(addedTransactionRespDTO.getId()).thenReturn(transactionId);
        when(addedTransactionRespDTO.getFromAccount()).thenReturn(123456789L);
        when(transactionService.addWithdrawToAccount(any(TransactionReqDTO.class))).thenReturn(addedTransactionRespDTO);

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "WITHDRAWAL",
                            "fromAccount": 123456789,
                            "fromAccountSortCode":""" + sortCode + """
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
        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addWithdrawToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("From account must not be null"));

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "WITHDRAWAL",
                            "fromAccount": null,
                            "fromAccountSortCode":"""+ sortCode + """
                            ,
                            "toAccount":null,
                            "toAccountSortCode":null,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("From account must not be null"));

            verify(transactionService).addWithdrawToAccount(any(TransactionReqDTO.class));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewWithdrawWithMissingFromSortCode() {
        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addWithdrawToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("From account must not be null"));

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
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("From account must not be null"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewWithdrawWithNonexistentAccount() {
        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addWithdrawToAccount(any(TransactionReqDTO.class))).thenThrow(new AccountNonexistentException("This account doesn't exist in our system"));

        try {
            mockMvc.perform(post("/transaction")
                            .content("""
                            {
                            "type": "WITHDRAWAL",
                            "fromAccount": 1234,
                            "fromAccountSortCode":"""+ sortCode + """
                            ,
                            "toAccount":null,
                            "toAccountSortCode":null,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound())
                    .andExpect(status().reason("This account doesn't exist in our system"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewTransfer() {
        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(addedTransactionRespDTO.getType()).thenReturn("TRANSFER");
        when(addedTransactionRespDTO.getId()).thenReturn(transactionId);
        when(addedTransactionRespDTO.getFromAccount()).thenReturn(123456789L);
        when(addedTransactionRespDTO.getToAccount()).thenReturn(876556765L);
        when(transactionService.addTransferToAccount(any(TransactionReqDTO.class))).thenReturn(addedTransactionRespDTO);

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "TRANSFER",
                            "fromAccount": 123456789,
                            "fromAccountSortCode": """ + sortCode + """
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
        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addTransferToAccount(any(TransactionReqDTO.class))).thenThrow(new IllegalArgumentException("Neither of the accounts are from our bank"));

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
                    .andExpect(status().isBadRequest())
                    .andExpect(status().reason("Neither of the accounts are from our bank"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void makeNewTransferWithNonexistentAccount() {
        TransactionRespDTO addedTransactionRespDTO = mock(TransactionRespDTO.class);
        UUID transactionId = UUID.randomUUID();

        when(transactionService.addTransferToAccount(any(TransactionReqDTO.class))).thenThrow(new AccountNonexistentException("The account you're trying to transfer from does not exist in our system"));

        try {
            mockMvc.perform(post("/transaction") // need to import sort code somehow
                            .content("""
                            {
                            "type": "TRANSFER",
                            "fromAccount": 1234,
                            "fromAccountSortCode":"""+ sortCode + """
                            ,
                            "toAccount": 876556765,
                            "toAccountSortCode": 1234,
                            "amount":150.00
                            }
                            """)
                            .accept(MediaType.APPLICATION_JSON)
                            .contentType(MediaType.APPLICATION_JSON))
                    .andExpect(status().isNotFound())
                    .andExpect(status().reason("The account you're trying to transfer from does not exist in our system"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
