package com.pokeshop.pokeshop.infrastructure.mapper;

import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import com.pokeshop.pokeshop.infrastructure.entity.CardEntity;

public class CardMapper {

    private CardMapper() {}

    public static CardEntity toEntity(Card card) {
        return new CardEntity(
                card.getCardId().value(),
                card.getName(),
                card.getRarity(),
                card.getEdition().toString(),
                card.getPhysicalState(),
                card.getStatus(),
                card.getPokemonType(),
                card.getIsHolographic(),
                card.getIllustration(),
                card.getCreationDate()
        );
    }

    public static Card toDomain(CardEntity entity) {
        return Card.builder()
                .cardId(new CardId(entity.getId()))
                .name(entity.getName())
                .rarity(entity.getRarity())
                .edition(parseEdition(entity.getEdition()))
                .physicalState(entity.getPhysicalState())
                .pokemonType(entity.getPokemonType())
                .isHolographic(entity.getIsHolographic())
                .illustration(entity.getIllustration())
                .creationDate(entity.getCreationDate())
                .build();
    }

    private static Edition parseEdition(String editionString) {
        String[] parts = editionString.split(",");
        if (parts.length == 3) {
            return new Edition(parts[0].trim(), parts[1].trim(), parts[2].trim());
        }
        return new Edition(editionString, "", "");
    }
}

