package com.ajij.tradesim.dto;

import com.ajij.tradesim.entity.Stock;
import java.math.BigDecimal;

public record StockResponse(String symbol, String name, BigDecimal currentPrice) {

    public static StockResponse from(Stock stock) {
        return new StockResponse(stock.getSymbol(), stock.getName(), stock.getCurrentPrice());
    }
}