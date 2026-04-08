package com.pokeshop.pokeshop.domain.exception;

public class ObjectValidationFailureException extends RuntimeException {

    public ObjectValidationFailureException(String message) {
        super(message);
    }
}
