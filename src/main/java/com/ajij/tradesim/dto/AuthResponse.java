package com.ajij.tradesim.dto;

public record AuthResponse(
        String token,
        String tokenType,
        String email,
        String fullName
) {
}