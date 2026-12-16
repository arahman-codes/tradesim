package com.ajij.tradesim.dto;

import java.math.BigDecimal;
import java.util.List;

public record PortfolioResponse(BigDecimal balance, BigDecimal stocksValue,
                                BigDecimal totalProfitLoss, List<HoldingResponse> holdings) {
}