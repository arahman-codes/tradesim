package com.ajij.tradesim.service;

import com.ajij.tradesim.dto.*;
import com.ajij.tradesim.entity.Holding;
import com.ajij.tradesim.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class PortfolioService {

    private final WalletRepository walletRepo;
    private final HoldingRepository holdingRepo;
    private final TradeTransactionRepository txRepo;

    public PortfolioService(WalletRepository walletRepo, HoldingRepository holdingRepo,
                            TradeTransactionRepository txRepo) {
        this.walletRepo = walletRepo;
        this.holdingRepo = holdingRepo;
        this.txRepo = txRepo;
    }

    public PortfolioResponse getPortfolio(String email) {
        BigDecimal balance = walletRepo.findByUserEmail(email).orElseThrow().getBalance();

        List<HoldingResponse> holdings = holdingRepo.findByUserEmail(email).stream()
                .map(this::toResponse)
                .toList();

        BigDecimal value = holdings.stream()
                .map(HoldingResponse::currentValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal profitLoss = holdings.stream()
                .map(HoldingResponse::profitLoss)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new PortfolioResponse(balance, value, profitLoss, holdings);
    }

    public List<TradeHistoryResponse> getHistory(String email) {
        return txRepo.findByUserEmailOrderByCreatedAtDesc(email).stream()
                .map(t -> new TradeHistoryResponse(t.getStock().getSymbol(), t.getType().name(),
                        t.getQuantity(), t.getPrice(), t.getCreatedAt()))
                .toList();
    }

    private HoldingResponse toResponse(Holding h) {
        BigDecimal qty = BigDecimal.valueOf(h.getQuantity());
        BigDecimal current = h.getStock().getCurrentPrice();
        BigDecimal value = current.multiply(qty);
        BigDecimal profitLoss = value.subtract(h.getAvgPrice().multiply(qty));

        return new HoldingResponse(h.getStock().getSymbol(), h.getQuantity(),
                h.getAvgPrice(), current, value, profitLoss);
    }
}