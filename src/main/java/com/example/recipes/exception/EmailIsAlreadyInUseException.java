package com.example.recipes.exception;

public class EmailIsAlreadyInUseException extends RuntimeException {
    public EmailIsAlreadyInUseException() {
        super("Email is already in use");
    }
}
