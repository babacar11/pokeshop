package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.RemoveCardCommand;
import com.pokeshop.pokeshop.application.exception.CardNotFoundException;
import com.pokeshop.pokeshop.application.exception.UseCaseFailureException;
import com.pokeshop.pokeshop.domain.entity.messages.RemovedCardMessageEvent;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.port.IDomainNotificationEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class RemoveCardOfCatalogUseCase {

    private final ICardRepository cardRepository;
    private final IDomainNotificationEvent notificationEvent;

    public RemoveCardOfCatalogUseCase(ICardRepository cardRepository, IDomainNotificationEvent notificationEvent) {
        this.cardRepository = cardRepository;
        this.notificationEvent = notificationEvent;
    }

    public void execute(RemoveCardCommand removeCardCommand) {
        try {
            var cardRemoved = cardRepository.removeCard(removeCardCommand.cardId())
                    .orElseThrow(() ->  new CardNotFoundException("Card with id " + removeCardCommand.cardId().value() + " not found"));
            notificationEvent.publishMessage(new RemovedCardMessageEvent(cardRemoved, "Card with id " + cardRemoved.getCardId().value() + " removed"));
            log.info("Successfully removed a card from catalog");
        } catch (CardNotFoundException ex) {
            log.error("Fail to get card from catalog : {}", ex.getMessage());
            throw new UseCaseFailureException("Fail to remove card from catalog");
        }
    }
}
