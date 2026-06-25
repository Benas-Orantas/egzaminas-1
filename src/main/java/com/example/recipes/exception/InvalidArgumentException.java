package com.example.recipes.exception;

public class InvalidArgumentException extends RuntimeException {
    public InvalidArgumentException() {
        super("That value is not allowed");
    }
}
