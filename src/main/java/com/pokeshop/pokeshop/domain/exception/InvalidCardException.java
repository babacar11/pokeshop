package com.pokeshop.pokeshop.domain.exception;

/**
 * Raise the card is not valid
 */
public class InvalidCardException extends RuntimeException {

    public InvalidCardException(String message) {
        super(message);
    }
}
