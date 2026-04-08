package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.domain.entity.card.*;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import com.pokeshop.pokeshop.fake.FakeCardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GetAllCardWithAvailableStatusFromCatalogUseCaseTest {

    private final ICardRepository fakeCardRepository = new FakeCardRepository();
    private GetAllCardWithAvailableStatusFromCatalogUseCase useCase =  new GetAllCardWithAvailableStatusFromCatalogUseCase(fakeCardRepository);

    @BeforeEach
    void setUp() {
       FakeCardRepository.reset();
    }

    @Test
    void execute_shouldReturnAvailableCards_whenCardsExist() {
        var card1 = createCard("1", "Pikachu");
        var card2 = createCard("2", "Charizard");
        fakeCardRepository.addNewCard(card1);
        fakeCardRepository.addNewCard(card2);

        var result = useCase.execute();

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void execute_shouldReturnEmptyList_whenNoCardsExist() {
        var result = useCase.execute();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    private Card createCard(String id, String name) {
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
}


