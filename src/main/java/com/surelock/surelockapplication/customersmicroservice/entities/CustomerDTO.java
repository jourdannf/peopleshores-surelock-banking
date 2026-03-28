package com.surelock.surelockapplication.customersmicroservice.entities;
import java.lang.Long;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class CustomerDTO {
    UUID id;
    String fullName;
    List<Long> accounts;

    public CustomerDTO(UUID id, String fullName, List<Long> accounts) {
        this.id = id;
        this.fullName = fullName;
        this.accounts = accounts;
    }

    public CustomerDTO(UUID id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.accounts = new ArrayList<Long>();
    }

    public CustomerDTO() {}

    public UUID getId() { return id; }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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
                "fullName='" + fullName + '\'' +
                ", accounts=" + accounts +
                '}';
    }
}
