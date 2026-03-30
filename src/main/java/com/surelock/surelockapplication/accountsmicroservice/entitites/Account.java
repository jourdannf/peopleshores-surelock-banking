package com.surelock.surelockapplication.accountsmicroservice.entitites;

import com.surelock.surelockapplication.transactionsmicroservice.entitites.Transaction;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Account implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "acc_seq")
    @SequenceGenerator(
            name = "acc_seq",
            sequenceName = "accountNumber",
            initialValue = 909009000,
            allocationSize = 13
    )

    @EqualsAndHashCode.Include
    private Long accountNumber;

    @Column(nullable = false)
    private String accHolder;

    private String accountName;

    @Builder.Default
    private BigDecimal balance = BigDecimal.ZERO;

    private BigDecimal overdraftLimit;

    private BigDecimal openingBalance;

    private int sortCode;

    private UUID customerId;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "transaction_Id")
    @Builder.Default
    private List<Transaction> transactions = new ArrayList<>();

    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("Invalid deposit, Amount must be at least $1");
        this.balance = this.balance.add(amount);
        return true;
    }

    public boolean withdraw(BigDecimal amount) {
        BigDecimal limit = (overdraftLimit != null) ? overdraftLimit : BigDecimal.valueOf(-500.00);

        if (this.balance.subtract(amount).compareTo(limit) < 0) {
            throw new IllegalStateException("Insufficient funds including overdraft");
        }
        this.balance = this.balance.subtract(amount);

        return true;
    }
}




