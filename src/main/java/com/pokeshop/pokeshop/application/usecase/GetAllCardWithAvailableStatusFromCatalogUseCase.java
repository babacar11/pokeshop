package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class GetAllCardWithAvailableStatusFromCatalogUseCase {

    private final ICardRepository cardRepository;

    public GetAllCardWithAvailableStatusFromCatalogUseCase(ICardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public List<Card> execute() {
        var cards = cardRepository.getAvailableCards();
        log.info("Successfully retrieve cards from catalog");
        return cards;
    }
}
