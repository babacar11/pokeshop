package com.pokeshop.pokeshop.domain.entity.messages;

import com.pokeshop.pokeshop.domain.entity.card.Card;

public record RemovedCardMessageEvent(Card card, String message) implements IDomainMessageEvent {
}
