package com.surelock.surelockapplication.customersmicroservice.entitites;
import java.util.Collections;
import java.util.List;

public class Customer {
    String firstName;
    String lastName;
    List<String> accounts; // TO-DO: should be Account type
//    List<String> transactions; // TO-DO: should be Transaction type

    public Customer (String firstName, String lastName, List<String> accounts) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accounts = accounts;
    }

    public Customer (String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accounts = Collections.emptyList();
    }

    // empty constructor, jackson json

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

    public List<String> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<String> accounts) {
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
