package com.pokeshop.pokeshop.domain.entity.card;

import com.pokeshop.pokeshop.domain.exception.ObjectValidationFailureException;
import lombok.Getter;

@Getter
public enum PokemonType {
    FIRE("FIRE"),
    WATER("WATER"),
    PLANT("PLANT"),
    ELECTRICAL("ELECTRICAL"),;

    private String value;

    PokemonType(String value) {
        this.value = value;
    }

    public static boolean validate(PokemonType type) {
        if(type != null && type.getValue() != null && !type.getValue().isEmpty()) return true;
        throw new ObjectValidationFailureException("Fail to validate pokemon type object");
    }
}
