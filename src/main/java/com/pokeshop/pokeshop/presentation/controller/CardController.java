package com.pokeshop.pokeshop.presentation.controller;

import com.pokeshop.pokeshop.application.usecase.*;
import com.pokeshop.pokeshop.presentation.dto.request.AddNewCardRequest;
import com.pokeshop.pokeshop.presentation.dto.request.GetCardRequest;
import com.pokeshop.pokeshop.presentation.dto.request.RemoveCardRequest;
import com.pokeshop.pokeshop.presentation.dto.request.SearchCardRequest;
import com.pokeshop.pokeshop.presentation.dto.response.ApiSuccessResponseHandler;
import com.pokeshop.pokeshop.presentation.dto.response.CardResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CardController {

    private final AddCardToCatalogUseCase addCardToCatalogUseCase;
    private final GetAllCardWithAvailableStatusFromCatalogUseCase getAllCardWithAvailableStatusFromCatalogUseCase;
    private final RemoveCardOfCatalogUseCase removeCardOfCatalogUseCase;
    private final GetCardFromCatalogUseCase getCardFromCatalogUseCase;
    private final SearchCardOnCatalogWithFilterUseCase searchCardOnCatalogWithFilterUseCase;

    @PostMapping("/v1/cards")
    public ResponseEntity<ApiSuccessResponseHandler> createCard(@RequestBody @Valid AddNewCardRequest addNewCardRequest) {
        addCardToCatalogUseCase.execute(addNewCardRequest.toCommand());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiSuccessResponseHandler("Card created successfully", HttpStatus.CREATED.value()));
    }

    @GetMapping("/v1/cards/available")
    public ResponseEntity<List<CardResponse>> getAllAvailableCards() {
        var cards = getAllCardWithAvailableStatusFromCatalogUseCase.execute();
        var cardResponses = cards.stream().map(CardResponse::fromDomain).toList();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cardResponses);
    }

    @GetMapping("/v1/cards/{cardId}")
    public ResponseEntity<CardResponse> getCardById(@PathVariable String cardId) {
        var request = new GetCardRequest(cardId);
        var card = getCardFromCatalogUseCase.execute(request.toCommand());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(CardResponse.fromDomain(card));
    }

    @DeleteMapping("/v1/cards/{cardId}")
    public ResponseEntity<ApiSuccessResponseHandler> removeCard(@PathVariable String cardId) {
        var request = new RemoveCardRequest(cardId);
        removeCardOfCatalogUseCase.execute(request.toRemoveCommand());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiSuccessResponseHandler("Card removed successfully", HttpStatus.OK.value()));
    }

    @GetMapping("/v1/cards")
    public ResponseEntity<List<CardResponse>> searchCards(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String rarity,
            @RequestParam(required = false) String edition,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String status
    ) {
        var request = new SearchCardRequest(name, rarity, edition, type, state, status);
        var cards = searchCardOnCatalogWithFilterUseCase.execute(request.toCommand());
        var cardResponses = cards.stream().map(CardResponse::fromDomain).toList();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(cardResponses);
    }
}
