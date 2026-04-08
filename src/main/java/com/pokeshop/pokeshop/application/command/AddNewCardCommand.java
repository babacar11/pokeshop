package com.pokeshop.pokeshop.application.command;

import com.pokeshop.pokeshop.domain.entity.card.PhysicalState;
import com.pokeshop.pokeshop.domain.entity.card.PokemonType;
import com.pokeshop.pokeshop.domain.entity.card.Rarity;
import com.pokeshop.pokeshop.domain.valueobject.Edition;

public record AddNewCardCommand(
        String name, Rarity rarity, Edition edition, PhysicalState physicalState, PokemonType pokemonType,
        boolean isHolographic, String illustration
) {
}
