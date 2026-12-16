package com.ajij.tradesim.service;

import com.ajij.tradesim.dto.TradeRequest;
import com.ajij.tradesim.dto.TradeResponse;
import com.ajij.tradesim.entity.*;
import com.ajij.tradesim.exception.TradeException;
import com.ajij.tradesim.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Service
public class TradeService {

    private final WalletRepository walletRepo;
    private final StockRepository stockRepo;
    private final HoldingRepository holdingRepo;
    private final TradeTransactionRepository txRepo;

    public TradeService(WalletRepository walletRepo, StockRepository stockRepo,
                        HoldingRepository holdingRepo, TradeTransactionRepository txRepo) {
        this.walletRepo = walletRepo;
        this.stockRepo = stockRepo;
        this.holdingRepo = holdingRepo;
        this.txRepo = txRepo;
    }

    @Transactional
    public TradeResponse buy(String email, TradeRequest req) {
        Wallet wallet = findWallet(email);
        Stock stock = findStock(req.symbol());
        User user = wallet.getUser();

        BigDecimal price = stock.getCurrentPrice();
        BigDecimal total = price.multiply(BigDecimal.valueOf(req.quantity()));

        if (wallet.getBalance().compareTo(total) < 0) {
            throw new TradeException("Balance kam hai");
        }
        wallet.setBalance(wallet.getBalance().subtract(total));

        Holding holding = holdingRepo.findByUserAndStock(user, stock)
                .orElseGet(() -> Holding.builder()
                        .user(user).stock(stock)
                        .quantity(0).avgPrice(BigDecimal.ZERO)
                        .build());

        int newQty = holding.getQuantity() + req.quantity();
        BigDecimal oldCost = holding.getAvgPrice().multiply(BigDecimal.valueOf(holding.getQuantity()));
        holding.setAvgPrice(oldCost.add(total)
                .divide(BigDecimal.valueOf(newQty), 2, RoundingMode.HALF_UP));
        holding.setQuantity(newQty);
        holdingRepo.save(holding);

        record(user, stock, TradeTransaction.Type.BUY, req.quantity(), price);
        return new TradeResponse(stock.getSymbol(), "BUY", req.quantity(), price, total, wallet.getBalance());
    }

    @Transactional
    public TradeResponse sell(String email, TradeRequest req) {
        Wallet wallet = findWallet(email);
        Stock stock = findStock(req.symbol());
        User user = wallet.getUser();

        Holding holding = holdingRepo.findByUserAndStock(user, stock)
                .orElseThrow(() -> new TradeException("Ye stock tumhare paas nahi hai"));

        if (holding.getQuantity() < req.quantity()) {
            throw new TradeException("Itne shares nahi hain");
        }

        BigDecimal price = stock.getCurrentPrice();
        BigDecimal total = price.multiply(BigDecimal.valueOf(req.quantity()));
        wallet.setBalance(wallet.getBalance().add(total));

        holding.setQuantity(holding.getQuantity() - req.quantity());
        if (holding.getQuantity() == 0) {
            holdingRepo.delete(holding);
        }

        record(user, stock, TradeTransaction.Type.SELL, req.quantity(), price);
        return new TradeResponse(stock.getSymbol(), "SELL", req.quantity(), price, total, wallet.getBalance());
    }

    private Wallet findWallet(String email) {
        return walletRepo.findByUserEmail(email)
                .orElseThrow(() -> new TradeException("Wallet nahi mila"));
    }

    private Stock findStock(String symbol) {
        return stockRepo.findBySymbol(symbol.trim().toUpperCase())
                .orElseThrow(() -> new TradeException("Stock nahi mila: " + symbol));
    }

    private void record(User user, Stock stock, TradeTransaction.Type type, int qty, BigDecimal price) {
        txRepo.save(TradeTransaction.builder()
                .user(user).stock(stock).type(type)
                .quantity(qty).price(price)
                .createdAt(LocalDateTime.now())
                .build());
    }
}