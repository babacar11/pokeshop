package com.pokeshop.pokeshop.domain.entity.card;

import com.pokeshop.pokeshop.domain.exception.ObjectValidationFailureException;
import lombok.Getter;

@Getter
public enum Status {
    AVAILABLE("Available"),
    RESERVED("Reserved"),
    SOLD("Sold"),
    REMOVED("REMOVED");

    private String description;

    Status(String description) {
        this.description = description;
    }

    public static boolean validate(Status status) {
        if(status != null && status.getDescription() != null && !status.getDescription().isEmpty()) return true;
        throw new ObjectValidationFailureException("Fail to validate status object");
    }
}
