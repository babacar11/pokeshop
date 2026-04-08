package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.AddNewCardCommand;
import com.pokeshop.pokeshop.application.exception.UseCaseFailureException;
import com.pokeshop.pokeshop.domain.entity.card.PhysicalState;
import com.pokeshop.pokeshop.domain.entity.card.PokemonType;
import com.pokeshop.pokeshop.domain.entity.card.Rarity;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.port.IDomainNotificationEvent;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import com.pokeshop.pokeshop.fake.FakeCardRepository;
import com.pokeshop.pokeshop.fake.FakeDomainNotificationEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class AddCardToCatalogUseCaseTest {

    private final FakeCardRepository fakeCardRepository = new FakeCardRepository();
    private final FakeDomainNotificationEvent fakeDomainNotificationEvent = new FakeDomainNotificationEvent();
    private final AddCardToCatalogUseCase useCase =  new AddCardToCatalogUseCase(fakeCardRepository, fakeDomainNotificationEvent);

    @BeforeEach
    void setUp() {
        FakeCardRepository.reset();
        FakeDomainNotificationEvent.reset();
    }
    @Test
    void shouldAddNewCardToCatalog_whenCardHasAllRequiredFields() {
        var command = createValidCardCommand();
        assertDoesNotThrow(() -> useCase.execute(command));

        assertFalse(FakeCardRepository.getCards().isEmpty());
        assertEquals(1,FakeCardRepository.getCards().size());
        assertEquals(command.name(), FakeCardRepository.getCards().getFirst().getName());
    }

    @Test
    void shouldFailToAddCard_whenCardNameIsMissing() {
        var command = createInValidCardCommand();
        var exception = assertThrows(UseCaseFailureException.class, () -> useCase.execute(command));
        assertEquals("Fail to add new card to catalog", exception.getMessage());
    }

    @Test
    void shouldNotifyNewCardReference_whenCardIsSuccessfullyAddedToCatalog() {
        var command = createValidCardCommand();
        useCase.execute(command);
        assertFalse(FakeDomainNotificationEvent.getPublishedMessages().isEmpty());
    }

    private AddNewCardCommand createValidCardCommand() {
        return new AddNewCardCommand(
                "Pikachu",
                Rarity.COMMON,
                new Edition("BASE", "Base Set", "1999"),
                PhysicalState.MINT,
                PokemonType.ELECTRICAL,
                false,
                "pikachu.png"
        );
    }

    private AddNewCardCommand createInValidCardCommand() {
        return new AddNewCardCommand(
                null,
                Rarity.COMMON,
                new Edition("BASE", "Base Set", "1999"),
                PhysicalState.MINT,
                PokemonType.ELECTRICAL,
                false,
                "pikachu.png"
        );
    }
}