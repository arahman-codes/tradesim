package com.ajij.tradesim.dto;

import java.math.BigDecimal;

public record ProfileResponse(
        String fullName,
        String email,
        BigDecimal balance
) {
}