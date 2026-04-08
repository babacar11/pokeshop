package com.pokeshop.pokeshop.fake;

import com.pokeshop.pokeshop.domain.entity.card.*;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.domain.valueobject.Edition;

import java.util.*;

public class FakeCardRepository implements ICardRepository {

    private final static List<Card> cards = new ArrayList<>();

    public   List<Card> searchedCards = new ArrayList<>();

    @Override
    public Optional<Card> addNewCard(Card card) {
        cards.add(card);
        return Optional.of(card);
    }

    @Override
    public Optional<Card> removeCard(CardId cardId) {
       var removed =  cards.removeIf( card -> card.getCardId().value().equals(cardId.value()));
       if(removed){
           return Optional.of(createValidCard(cardId.value()));
         }
        return Optional.empty();
    }

    @Override
    public List<Card> getAvailableCards() {
        return cards;
    }

    @Override
    public Optional<Card> getCardById(CardId cardId) {
        return  cards.stream().filter(card -> card.getCardId().value().equals(cardId.value())).findFirst();
    }

    @Override
    public List<Card> searchCardBasedOnFilter(Map<CardFilter, String> filters) {
        return this.searchedCards;
    }

    private Card createValidCard(String cardId) {
    return     Card.builder()
                .cardId(new CardId(cardId))
                .name("Pikachu")
                .rarity(Rarity.COMMON)
                .edition(new Edition("BASE", "Base Set", "1999"))
                .physicalState(PhysicalState.MINT)
                .pokemonType(PokemonType.ELECTRICAL)
                .isHolographic(false)
                .illustration("pikachu.png")
                .build();
    }


    public static List<Card> getCards() {
        return cards;
    }

    public static void reset() {
        cards.clear();
    }

    public static Card createValidCard(String id, String name) {
        return Card.builder()
                .cardId(new CardId(id))
                .name(name)
                .rarity(Rarity.COMMON)
                .edition(new Edition("BASE", "Base Set", "1999"))
                .physicalState(PhysicalState.MINT)
                .pokemonType(PokemonType.ELECTRICAL)
                .isHolographic(false)
                .illustration("illustration.png")
                .build();
    }

    public static Card createCard(String id, String name, Rarity rarity, PokemonType pokemonType, PhysicalState physicalState) {
        return Card.builder()
                .cardId(new CardId(id))
                .name(name)
                .rarity(rarity)
                .edition(new Edition("BASE", "Base Set", "1999"))
                .physicalState(physicalState)
                .pokemonType(pokemonType)
                .isHolographic(false)
                .illustration("illustration.png")
                .build();
    }

    public static Card createCardWithEdition(String id, String name, Edition edition) {
        return Card.builder()
                .cardId(new CardId(id))
                .name(name)
                .rarity(Rarity.COMMON)
                .edition(edition)
                .physicalState(PhysicalState.MINT)
                .pokemonType(PokemonType.ELECTRICAL)
                .isHolographic(false)
                .illustration("illustration.png")
                .build();
    }

    public static void addCardToRepository(Card card) {
        cards.add(card);
    }

    public static void addCardToRepository(List<Card> cardsToAdd) {
        cards.addAll(cardsToAdd);
    }


}



public interface ICardSearchQuery {
    Optional<List<Card>> search(filters: Map<CardFilter, String>);
}

public class FakeCardSearchQuery implements ICardSearchQuery {
    public final Optional<List<Card>> returnedCards = Optional.empty();
    public final Map<CardFilter, String> usedFilters = new HashMap<>();

    @Override
    public Optional<List<Card>> search(Map<CardFilter, String> filters) {
        this.usedFilters = filters;
        return returnedCards;
    }
}