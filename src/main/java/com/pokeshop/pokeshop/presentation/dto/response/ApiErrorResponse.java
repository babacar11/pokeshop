package com.pokeshop.pokeshop.presentation.dto.response;

import java.time.LocalDateTime;

public record ApiErrorResponse(int status, String message, String apiPath, LocalDateTime timestamp) {
}
