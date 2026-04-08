package com.pokeshop.pokeshop.domain.entity.card;

import lombok.Getter;

@Getter
public enum CardFilter {
    NAME("name"),
    RARITY("rarity"),
    EDITION("edition"),
    TYPE("type"),
    STATE("state"),
    STATUS("status");

    private final String value;

    CardFilter(String value) {
        this.value = value;
    }
}
