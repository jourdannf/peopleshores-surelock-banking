package com.surelock.surelockapplication.exceptions;

public class AccountNonexistentException extends RuntimeException {
    public AccountNonexistentException(String message) {
        super(message);
    }
}
