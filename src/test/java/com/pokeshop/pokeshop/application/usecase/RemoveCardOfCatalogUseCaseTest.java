package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.RemoveCardCommand;
import com.pokeshop.pokeshop.application.exception.UseCaseFailureException;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.port.IDomainNotificationEvent;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.fake.FakeCardRepository;
import com.pokeshop.pokeshop.fake.FakeDomainNotificationEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;


class RemoveCardOfCatalogUseCaseTest {

    private final ICardRepository fakeCardRepository = new FakeCardRepository();
    private final IDomainNotificationEvent fakeDomainNotificationEvent = new FakeDomainNotificationEvent();

    private RemoveCardOfCatalogUseCase useCase = new RemoveCardOfCatalogUseCase(fakeCardRepository, fakeDomainNotificationEvent);

    @BeforeEach
    void setUp(){
        FakeCardRepository.reset();
            FakeDomainNotificationEvent.reset();
    }

    @Test
    void execute_shouldRemoveCardSuccessfully_whenCardExists() {
        var cardId = new CardId("123");
        var command = new RemoveCardCommand(cardId);
        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createValidCard(cardId.value(), "Pikachu")
        );

        assertDoesNotThrow(() -> useCase.execute(command));

        assertTrue(FakeCardRepository.getCards().isEmpty());
        assertFalse(FakeDomainNotificationEvent.getPublishedMessages().isEmpty());
        assertEquals(1, FakeDomainNotificationEvent.getPublishedMessages().size());
    }

    @Test
    void execute_shouldThrowUseCaseFailureException_whenCardNotFound() {
        var cardId = new CardId("non-existent");
        var command = new RemoveCardCommand(cardId);

        var exception = assertThrows(UseCaseFailureException.class, () -> useCase.execute(command));

        assertEquals("Fail to remove card from catalog", exception.getMessage());
        assertTrue(FakeDomainNotificationEvent.getPublishedMessages().isEmpty());
    }

//    @Test
//    void execute_shouldPublishNotification_whenCardRemovedSuccessfully() {
//        var cardId = new CardId("456");
//        var command = new RemoveCardCommand(cardId);
//        var removedCard = createCard(cardId, "Charizard");
//        when(fakeCardRepository.removeCard(cardId)).thenReturn(Optional.of(removedCard));
//
//        useCase.execute(command);
//
//
//    }
//
//
//
//    private Card createCard(CardId cardId, String name) {
//        return Card.builder()
//                .cardId(cardId)
//                .name(name)
//                .rarity(Rarity.RARE)
//                .edition(new Edition("BASE", "Base Set", "1999"))
//                .physicalState(PhysicalState.MINT)
//                .pokemonType(PokemonType.WATER)
//                .isHolographic(false)
//                .illustration("illustration.png")
//                .build();
//    }
}

