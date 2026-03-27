package com.surelock.surelockapplication.transactionsmicroservice.entitites;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Getter
@Setter
public class Transaction implements Serializable {
    //Need Account Service here

    @Id
    private Long id;
}
