package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.AddNewCardCommand;
import com.pokeshop.pokeshop.application.exception.UseCaseFailureException;
import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.entity.messages.NewCardReferenceMessageEventI;
import com.pokeshop.pokeshop.domain.exception.InvalidCardException;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.port.IDomainNotificationEvent;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Slf4j
@Component
public class AddCardToCatalogUseCase {

    private final ICardRepository cardRepository;
    private final IDomainNotificationEvent notification;

    public AddCardToCatalogUseCase(ICardRepository cardRepository, IDomainNotificationEvent notification) {
        this.cardRepository = cardRepository;
        this.notification = notification;
    }

    public void execute(AddNewCardCommand addNewCardCommand) { // Wrapper Command
        try {
            var card = Card.builder()
                    .cardId(new CardId(UUID.randomUUID().toString()))
                    .name(addNewCardCommand.name())
                    .rarity(addNewCardCommand.rarity())
                    .edition(addNewCardCommand.edition())
                    .physicalState(addNewCardCommand.physicalState())
                    .pokemonType(addNewCardCommand.pokemonType())
                    .isHolographic(addNewCardCommand.isHolographic())
                    .illustration(addNewCardCommand.illustration())
                    .build();
            cardRepository.addNewCard(card);
            notification.publishMessage(new NewCardReferenceMessageEventI(card, "New card added to the catalog"));
            log.info("Successfully added new card to catalog");
        } catch (InvalidCardException ex) {
            log.error("Fail to add card to catalog : {}", ex.getMessage());
            throw new UseCaseFailureException("Fail to add new card to catalog");
        }
    }
}
