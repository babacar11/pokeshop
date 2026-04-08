package com.pokeshop.pokeshop.application.usecase;

import com.pokeshop.pokeshop.application.command.SearchCommand;
import com.pokeshop.pokeshop.domain.entity.card.*;
import com.pokeshop.pokeshop.domain.port.ICardRepository;
import com.pokeshop.pokeshop.domain.valueobject.Edition;
import com.pokeshop.pokeshop.fake.FakeCardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SearchCardOnCatalogWithFilterUseCaseTest {

    private final FakeCardRepository fakeCardRepository = new FakeCardRepository();
    private SearchCardOnCatalogWithFilterUseCase useCase = new SearchCardOnCatalogWithFilterUseCase(fakeCardRepository);

    @BeforeEach
    void setUp() {
        FakeCardRepository.reset();
    }

    @Test
    void execute_shouldReturnEmptyList_whenNoCardsExist() {
        var filters = Map.of(CardFilter.NAME, "Pikachu");
        var command = new SearchCommand(filters);
        var result = useCase.execute(command);
        assertTrue(result.isEmpty());
    }

    @Test
    void execute_shouldCallSearchCardBasedOnFilter_whenCardsExist() {
        var expectedCard = FakeCardRepository.createValidCard("1", "Pikachu");
        fakeCardRepository.searchedCards = List.of(expectedCard);
        var command = new SearchCommand(filters);

        var result = useCase.execute(command);

        assertEquals(1, result.size());
        assertEquals("Pikachu", result.get(0).getName()); // check if the returned card is the expected one
    }

    @Test
    void execute_shouldFilterByName_whenNameFilterProvided() {
        var filters = Map.of(CardFilter.NAME, "Pikachu");
        var command = new SearchCommand(filters);
        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createValidCard("1", "Pikachu")
        );
        var result = useCase.execute(command);

        assertEquals(1, result.size());
        assertEquals("Pikachu", result.get(0).getName());
    }

    @Test
    void execute_shouldFilterByRarity_whenRarityFilterProvided() {
         FakeCardRepository.addCardToRepository(
                 FakeCardRepository.createCard("2", "Charizard", Rarity.RARE, PokemonType.FIRE, PhysicalState.MINT)
         );
        var filters = Map.of(CardFilter.RARITY, "RARE");
        var command = new SearchCommand(filters);
        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createValidCard("2", "Charizard")
        );
        var result = useCase.execute(command);

        assertEquals(1, result.size());
        assertEquals("Charizard", result.get(0).getName());
    }

    @Test
    void execute_shouldFilterByType_whenTypeFilterProvided() {
        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createCard("2", "Charizard", Rarity.RARE, PokemonType.FIRE, PhysicalState.MINT)
        );
        var filters = Map.of(CardFilter.TYPE, "FIRE");
        var command = new SearchCommand(filters);

        var result = useCase.execute(command);

        assertEquals(1, result.size());
        assertEquals("Charizard", result.get(0).getName());
    }

    @Test
    void execute_shouldFilterByPhysicalState_whenStateFilterProvided() {
        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createCard("2", "Charizard", Rarity.RARE, PokemonType.FIRE, PhysicalState.DAMAGED)
        );
        var filters = Map.of(CardFilter.STATE, "DAMAGED");
        var command = new SearchCommand(filters);
        var result = useCase.execute(command);

        assertEquals(1, result.size());
        assertEquals("Charizard", result.get(0).getName());
    }

    @Test
    void execute_shouldFilterByEdition_whenEditionFilterProvided() {

        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createCardWithEdition("2", "Charizard", new Edition("JUNGLE", "Jungle", "1999"))
        );
        var filters = Map.of(CardFilter.EDITION, "Jungle");
        var command = new SearchCommand(filters);
        var result = useCase.execute(command);

        assertEquals(1, result.size());
        assertEquals("Charizard", result.get(0).getName());
    }

    @Test
    void execute_shouldApplyMultipleFilters_whenMultipleFiltersProvided() {
        FakeCardRepository.addCardToRepository(
                FakeCardRepository.createCard("2", "Raichu", Rarity.RARE, PokemonType.ELECTRICAL, PhysicalState.MINT))
                ;
        Map<CardFilter, String> filters = new HashMap<>();
        filters.put(CardFilter.TYPE, "ELECTRICAL");
        filters.put(CardFilter.RARITY, "RARE");
        var command = new SearchCommand(filters);


        var result = useCase.execute(command);

        assertEquals(1, result.size());
        assertEquals("Raichu", result.get(0).getName());
    }

    @Test
    void execute_shouldReturnAllFilteredCards_whenEmptyFiltersProvided() {
        FakeCardRepository
                .addCardToRepository(
                        List.of(
                                FakeCardRepository.createCard("1", "Pikachu", Rarity.COMMON, PokemonType.ELECTRICAL, PhysicalState.MINT),
                                FakeCardRepository.createCard("2", "Charizard", Rarity.RARE, PokemonType.FIRE, PhysicalState.MINT)
                        )
                );
        Map<CardFilter, String> filters = new HashMap<>();
        var command = new SearchCommand(filters);

        var result = useCase.execute(command);

        assertEquals(2, result.size());
    }

    @Test
    void execute_shouldReturnEmptyList_whenNoCardsMatchFilter() {
        FakeCardRepository
                .addCardToRepository(
                        FakeCardRepository.createCard("1", "Pikachu", Rarity.COMMON, PokemonType.ELECTRICAL, PhysicalState.MINT)
                );
        var filters = Map.of(CardFilter.NAME, "Charizard");
        var command = new SearchCommand(filters);

        var result = useCase.execute(command);

        assertTrue(result.isEmpty());
    }
}
