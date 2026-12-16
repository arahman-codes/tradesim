package com.ajij.tradesim.dto;

import java.math.BigDecimal;

public record TradeResponse(String symbol, String type, int quantity,
                            BigDecimal price, BigDecimal total, BigDecimal balance) {
}