package com.surelock.surelockapplication.customersmicroservice.entities;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class CustomerDTO {
    UUID id;
    String firstName;
    String lastName;
    List<Account> accounts;

    public CustomerDTO(UUID id, String firstName, String lastName, List<Account> accounts) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accounts = accounts;
    }

    public CustomerDTO(UUID id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accounts = Collections.emptyList();
    }

    public CustomerDTO() {}

    public UUID getId() { return id; }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", accounts=" + accounts +
                '}';
    }
}
