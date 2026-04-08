package com.pokeshop.pokeshop.application.exception;

public class UseCaseFailureException extends RuntimeException {
    public UseCaseFailureException(String message) {
        super(message);
    }
}
