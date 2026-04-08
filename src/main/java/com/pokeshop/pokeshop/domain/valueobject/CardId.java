package com.pokeshop.pokeshop.domain.valueobject;

public record CardId(String value) {
    public boolean validate() {
        return value != null && !value.isEmpty();
    }


}
