package ru.tearose.cardservice.exception;

public class DbNotFoundException extends RuntimeException {

    public DbNotFoundException(String message) {
        super(message);
    }
}
