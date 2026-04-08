package com.pokeshop.pokeshop.application.command;

import com.pokeshop.pokeshop.domain.entity.card.CardFilter;

import java.util.Map;

public record SearchCommand (Map<CardFilter, String> filters) {
}
