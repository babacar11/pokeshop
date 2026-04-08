package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.GetCardCommand;
import com.pokeshop.pokeshop.application.exception.CardNotFoundException;
import com.pokeshop.pokeshop.application.exception.UseCaseFailureException;
import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class GetCardFromCatalogUseCase {

    private final ICardRepository cardRepository;

    public GetCardFromCatalogUseCase(ICardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Card execute(GetCardCommand getCardCommand) {
        try {
            var cardId = getCardCommand.cardId();
            var card = cardRepository.getCardById(getCardCommand.cardId()).orElseThrow(() -> new CardNotFoundException("Card with id " + cardId.value() + " not found"));
            log.info("Card with id {} found", cardId);
            return card;
        } catch (CardNotFoundException ex) {
            log.error("Fail to get card from catalog : {}", ex.getMessage());
            throw ex;
        }
    }
}
