package com.pokeshop.pokeshop.domain.exception;

/**
 * Raise the card status is not valid
 */
public class InvalidCardStatusException extends RuntimeException {

    public InvalidCardStatusException(String message) {
        super(message);
    }
}
