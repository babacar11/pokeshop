package com.pokeshop.pokeshop.presentation.dto.request;

import com.pokeshop.pokeshop.application.command.GetCardCommand;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record GetCardRequest(
        @NotNull
        @NotBlank
        String cardId
) {
    public GetCardCommand toCommand() {
        return new GetCardCommand(new CardId(cardId));
    }
}

