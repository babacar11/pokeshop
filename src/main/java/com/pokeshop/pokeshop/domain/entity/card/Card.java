package com.pokeshop.pokeshop.domain.entity.card;

import com.pokeshop.pokeshop.domain.exception.InvalidCardException;
import com.pokeshop.pokeshop.domain.exception.InvalidCardStatusException;
import com.pokeshop.pokeshop.domain.exception.ObjectValidationFailureException;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

@Getter
@Setter
@Slf4j
public class Card {

    private CardId cardId;

    private String name;

    private Rarity rarity;

    private Edition edition;

    private PhysicalState physicalState;

    private Status status;

    private PokemonType pokemonType;

    private Boolean isHolographic;

    private String illustration;

    private LocalDateTime creationDate;

    private Card(CardId cardId, String name, Rarity rarity, Edition edition, PhysicalState physicalState, PokemonType pokemonType, Boolean isHolographic, String illustration, LocalDateTime creationDate) {
        this.name = name;
        this.rarity = rarity;
        this.edition = edition;
        this.physicalState = physicalState;
        this.status = Status.AVAILABLE;
        this.cardId = cardId;
        this.pokemonType = pokemonType;
        this.isHolographic = isHolographic;
        this.illustration = illustration;
        this.creationDate = creationDate;
    }

    public void payCard() {
        if (status.equals(Status.SOLD)) return;
        if (!status.equals(Status.RESERVED))
            throw new InvalidCardStatusException("The card must be reserved in order to be paid");
        this.status = Status.SOLD;
    }

    public void reserveCard() {
        if (status.equals(Status.RESERVED)) return;
        if (!status.equals(Status.AVAILABLE))
            throw new InvalidCardStatusException("The card must be available in order to be reserved");
        this.status = Status.RESERVED;
    }

    public void removeCard() {
        if (status.equals(Status.REMOVED)) return;
        if (status.equals(Status.SOLD))
            throw new InvalidCardStatusException("The card must not be sold in order to be removed");
        this.status = Status.REMOVED;
    }

    public void makeCardAvailable() {
        if (status.equals(Status.AVAILABLE)) return;
        if (status.equals(Status.SOLD))
            throw new InvalidCardStatusException("The card must not be sold in order to be available");
        this.status = Status.AVAILABLE;
    }

    public static CardBuilder builder() {
        return new CardBuilder();
    }

    public static class CardBuilder {

        private CardId cardId;
        private String name;
        private Rarity rarity;
        private Edition edition;
        private PhysicalState physicalState;
        private PokemonType pokemonType;
        private Boolean isHolographic = false;
        private String illustration;
        private LocalDateTime creationDate;

        public CardBuilder cardId(CardId cardId) {
            this.cardId = cardId;
            return this;
        }

        public CardBuilder name(String name) {
            this.name = name;
            return this;
        }

        public CardBuilder rarity(Rarity rarity) {
            this.rarity = rarity;
            return this;
        }

        public CardBuilder edition(Edition edition) {
            this.edition = edition;
            return this;
        }

        public CardBuilder physicalState(PhysicalState physicalState) {
            this.physicalState = physicalState;
            return this;
        }

        public CardBuilder pokemonType(PokemonType pokemonType) {
            this.pokemonType = pokemonType;
            return this;
        }

        public CardBuilder isHolographic(Boolean isHolographic) {
            this.isHolographic = isHolographic;
            return this;
        }

        public CardBuilder illustration(String illustration) {
            this.illustration = illustration;
            return this;
        }

        public CardBuilder creationDate(LocalDateTime creationDate) {
            this.creationDate = creationDate;
            return this;
        }

        public Card build() {
            validate();
            return new Card(cardId, name, rarity, edition, physicalState, pokemonType, isHolographic, illustration, creationDate);
        }

        private void validate() {
            try {
                if (name != null && !name.isEmpty()
                        && Rarity.validate(rarity)
                        && Edition.validate(edition)
                        && PhysicalState.validate(physicalState)) return;
                throw new ObjectValidationFailureException("Fail to validate card object");
            } catch (ObjectValidationFailureException ex) {
                log.error(ex.getMessage());
            }
            throw new InvalidCardException("Please set the value of name, rarity, edition, physical state correctly");
        }
    }
}
