package com.surelock.surelockapplication.customersmicroservice.entities;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Long;


import java.lang.Long;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class CustomerDTO {
    UUID id;
    String firstName;
    String lastName;
    List<Long> accounts;


    public CustomerDTO(UUID id, String firstName, String lastName, List<Long> accounts) {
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

    public List<Long> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Long> accounts) {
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
