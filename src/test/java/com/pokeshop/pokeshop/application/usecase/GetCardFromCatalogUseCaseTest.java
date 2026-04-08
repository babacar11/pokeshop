package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.GetCardCommand;
import com.pokeshop.pokeshop.application.exception.CardNotFoundException;
import com.pokeshop.pokeshop.domain.entity.card.Card;
import com.pokeshop.pokeshop.domain.entity.card.PhysicalState;
import com.pokeshop.pokeshop.domain.entity.card.PokemonType;
import com.pokeshop.pokeshop.domain.entity.card.Rarity;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import com.pokeshop.pokeshop.fake.FakeCardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.*;


class GetCardFromCatalogUseCaseTest {

    private final ICardRepository fakeCardRepository = new FakeCardRepository();
    private final GetCardFromCatalogUseCase useCase = new GetCardFromCatalogUseCase(fakeCardRepository);

    @BeforeEach
    void setUp() {
        FakeCardRepository.reset();
    }

    @Test
    void execute_shouldReturnCard_whenCardExists() {
        var cardId = new CardId("123");
        var command = new GetCardCommand(cardId);
        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createValidCard(cardId.value(), "Pikachu")
        );
        var result = useCase.execute(command);

        assertNotNull(result);
        assertEquals("Pikachu", result.getName());
        assertEquals(cardId, result.getCardId());
    }

    @Test
    void execute_shouldThrowCardNotFoundException_whenCardNotFound() {
        var cardId = new CardId("non-existent");
        var command = new GetCardCommand(cardId);
        var exception = assertThrows(CardNotFoundException.class, () -> useCase.execute(command));
        assertEquals("Card with id " + cardId.value() + " not found", exception.getMessage());
    }
}


