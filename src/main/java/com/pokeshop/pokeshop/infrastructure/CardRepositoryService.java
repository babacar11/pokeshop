package com.pokeshop.pokeshop.infrastructure;

import com.pokeshop.pokeshop.application.exception.CardNotFoundException;
import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.entity.card.CardFilter;
import com.pokeshop.pokeshop.domain.entity.card.Status;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.infrastructure.mapper.CardMapper;
import com.pokeshop.pokeshop.infrastructure.repository.CardRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CardRepositoryService implements ICardRepository {

    private final CardRepositoryJpa cardRepositoryJpa;

    @Override
    public Optional<Card> addNewCard(Card card) {
        var cardEntity = CardMapper.toEntity(card);
        var savedCardEntity = cardRepositoryJpa.save(cardEntity);
        return Optional.of(CardMapper.toDomain(savedCardEntity));
    }

    @Override
    public Optional<Card> removeCard(CardId cardId) {
        var card = cardRepositoryJpa.findById(cardId.value()).orElseThrow(() -> new CardNotFoundException("Card with id " + cardId + " not found"));
        cardRepositoryJpa.delete(card);
        return Optional.of(CardMapper.toDomain(card));
    }

    @Override
    public List<Card> getAvailableCards() {
        return cardRepositoryJpa.findByStatus(Status.AVAILABLE)
                .stream()
                .map(CardMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Card> getCardById(CardId cardId) {
        return cardRepositoryJpa.findById(cardId.value())
                .map(CardMapper::toDomain);
    }

    @Override
    public List<Card> searchCardBasedOnFilter(Map<CardFilter, String> filters) {
        var cards = getAvailableCards();
        if (filters == null || filters.isEmpty()) {
            return cards;
        }



        return cards.stream()
                .filter(card -> matchesAllFilters(card, filters))
                .toList();
    }

    private boolean matchesAllFilters(Card card, Map<CardFilter, String> filters) {
        for (var entry : filters.entrySet()) {
            if (!matchesFilter(card, entry.getKey(), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    private boolean matchesFilter(Card card, CardFilter filter, String value) {
        return switch (filter) {
            case NAME -> card.getName() != null && card.getName().contains(value);
            case RARITY -> card.getRarity() != null && card.getRarity().name().contains(value);
            case EDITION -> card.getEdition() != null && card.getEdition().getFullEdition().toLowerCase().contains(value.toLowerCase());
            case TYPE -> card.getPokemonType() != null && card.getPokemonType().name().contains(value);
            case STATE -> card.getPhysicalState() != null && card.getPhysicalState().name().contains(value);
            case STATUS -> card.getStatus() != null && card.getStatus().name().contains(value);
        };
    }
}
