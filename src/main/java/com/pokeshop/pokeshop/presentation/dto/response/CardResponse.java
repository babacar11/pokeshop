package com.pokeshop.pokeshop.presentation.dto.response;

import com.pokeshop.pokeshop.domain.entity.card.*;

import java.time.LocalDateTime;

public record CardResponse(
        String cardId,
        String name,
        Rarity rarity,
        String edition,
        PhysicalState physicalState,
        Status status,
        PokemonType pokemonType,
        Boolean isHolographic,
        String illustration,
        LocalDateTime creationDate
) {
    public static CardResponse fromDomain(Card card) {
        return new CardResponse(
                card.getCardId().value(),
                card.getName(),
                card.getRarity(),
                card.getEdition().getFullEdition(),
                card.getPhysicalState(),
                card.getStatus(),
                card.getPokemonType(),
                card.getIsHolographic(),
                card.getIllustration(),
                card.getCreationDate()
        );
    }
}
