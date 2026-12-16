package com.ajij.tradesim.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TradeHistoryResponse(String symbol, String type, int quantity,
                                   BigDecimal price, LocalDateTime createdAt) {
}