package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.SearchCommand;
import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
public class SearchCardOnCatalogWithFilterUseCase {

    private final ICardRepository cardRepository;

    public SearchCardOnCatalogWithFilterUseCase(ICardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public List<Card> execute(SearchCommand searchCommand) {
        var cards = cardRepository.getAvailableCards();
        if (cards.isEmpty()) return cards;
        List<Card> filteredCards = cardRepository.searchCardBasedOnFilter(searchCommand.filters());
        log.info("Successfully filtered cards {} based on filter(s)", searchCommand.filters().size());
        return filteredCards;
    }
}
