package com.pokeshop.pokeshop.domain.port;

import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.entity.card.CardFilter;
import com.pokeshop.pokeshop.domain.valueobject.CardId;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICardRepository {

    Optional<Card> addNewCard(Card card);

    Optional<Card> removeCard(CardId cardId);

    List<Card> getAvailableCards();

    Optional<Card> getCardById(CardId cardId);

    List<Card> searchCardBasedOnFilter(Map<CardFilter, String> filters);

}
