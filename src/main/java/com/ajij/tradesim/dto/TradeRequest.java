package com.ajij.tradesim.dto;

import jakarta.validation.constraints.*;

public record TradeRequest(
        @NotBlank String symbol,
        @Min(1) @Max(10000) int quantity) {
}