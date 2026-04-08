package com.pokeshop.pokeshop.presentation.dto.request;

import com.pokeshop.pokeshop.application.command.SearchCommand;
import com.pokeshop.pokeshop.domain.entity.card.CardFilter;

import java.util.HashMap;
import java.util.Map;

public record SearchCardRequest(
        String name,
        String rarity,
        String edition,
        String type,
        String state,
        String status
) {
    public SearchCommand toCommand() {
        Map<CardFilter, String> filters = new HashMap<>();

        if (name != null && !name.isBlank()) {
            filters.put(CardFilter.NAME, name);
        }
        if (rarity != null && !rarity.isBlank()) {
            filters.put(CardFilter.RARITY, rarity);
        }
        if (edition != null && !edition.isBlank()) {
            filters.put(CardFilter.EDITION, edition);
        }
        if (type != null && !type.isBlank()) {
            filters.put(CardFilter.TYPE, type);
        }
        if (state != null && !state.isBlank()) {
            filters.put(CardFilter.STATE, state);
        }
        if (status != null && !status.isBlank()) {
            filters.put(CardFilter.STATUS, status);
        }

        return new SearchCommand(filters);
    }
}

