package com.pokeshop.pokeshop.presentation.dto.request;

import com.pokeshop.pokeshop.application.command.RemoveCardCommand;
import com.pokeshop.pokeshop.domain.valueobject.CardId;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RemoveCardRequest(
        @NotNull
        @NotBlank
        String id) {

    public RemoveCardCommand toRemoveCommand() {
        return new RemoveCardCommand(new CardId(id));
    }
}
