package com.ajij.tradesim.dto;

import java.math.BigDecimal;

public record HoldingResponse(String symbol, int quantity, BigDecimal avgPrice,
                              BigDecimal currentPrice, BigDecimal currentValue,
                              BigDecimal profitLoss) {
}