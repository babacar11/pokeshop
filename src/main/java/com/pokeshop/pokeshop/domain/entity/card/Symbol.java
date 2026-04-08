package com.pokeshop.pokeshop.domain.entity.card;

import com.pokeshop.pokeshop.domain.exception.ObjectValidationFailureException;
import lombok.Getter;

@Getter
public enum Symbol {
    CERCLE("Cercle"),
    STAR("Star"),
    DIAMOND("Diamond"),
    STAR_AND_HOLO("Star and Holo"),
    GOLDEN_STAR("Golden Star"),
    SECRET("Secret"),;

    private String value;

    Symbol(String value) {
        this.value = value;
    }

    public static boolean validate(Symbol symbol) {
        if(symbol != null && symbol.value != null) return true;
        throw new ObjectValidationFailureException("Fail to validate Symbol object");
    }
}

