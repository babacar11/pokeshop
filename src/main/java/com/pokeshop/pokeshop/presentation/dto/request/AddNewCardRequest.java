package com.pokeshop.pokeshop.presentation.dto.request;

import com.pokeshop.pokeshop.application.command.AddNewCardCommand;
import com.pokeshop.pokeshop.domain.entity.card.PhysicalState;
import com.pokeshop.pokeshop.domain.entity.card.PokemonType;
import com.pokeshop.pokeshop.domain.entity.card.Rarity;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import jakarta.validation.constraints.NotNull;

public record AddNewCardRequest(
        @NotNull String name,
        @NotNull Rarity rarity,
        @NotNull Edition edition,
        @NotNull PhysicalState physicalState,
        PokemonType pokemonType,
        boolean isHolographic,
        String illustration
) {

    public AddNewCardCommand toCommand() {
        return new AddNewCardCommand(
                name,
                rarity,
                edition,
                physicalState,
                pokemonType,
                isHolographic,
                illustration
        );
    }
}
