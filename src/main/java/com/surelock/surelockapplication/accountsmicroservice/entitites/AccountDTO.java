package com.surelock.surelockapplication.accountsmicroservice.entitites;
import java.math.BigDecimal;
public record AccountDTO(
            Long accountNumber,
            String accHolder,
            String accName,
            String sortCode,
            BigDecimal balance
    ) {}


