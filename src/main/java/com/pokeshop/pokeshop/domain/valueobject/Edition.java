package com.pokeshop.pokeshop.domain.valueobject;

import com.pokeshop.pokeshop.domain.exception.ObjectValidationFailureException;

public record Edition(String originalExtension, String code, String releaseYear) {

    public static boolean validate(Edition edition) {
        if (edition != null && edition.originalExtension != null && !edition.originalExtension.isEmpty()
                && edition.code != null && !edition.code.isEmpty()
                && edition.releaseYear != null && !edition.releaseYear.isEmpty())
            return true;
        throw new ObjectValidationFailureException("Fail to validate edition object");
    }

    public String getFullEdition() {
        return String.format("%s, %s, %s", this.originalExtension, this.code, this.releaseYear);
    }
}
