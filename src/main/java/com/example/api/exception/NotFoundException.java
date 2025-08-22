package com.example.api.exception;

public class NotFoundException extends Exception{ // checked
    public NotFoundException(String message) {
        super(message);
    }
}
