package com.pokeshop.pokeshop.application.command;

import com.pokeshop.pokeshop.domain.valueobject.CardId;

public record RemoveCardCommand(CardId cardId) {
}
