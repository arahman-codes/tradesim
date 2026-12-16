package com.ajij.tradesim.service;

import com.ajij.tradesim.dto.StockResponse;
import com.ajij.tradesim.repository.StockRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    private final StockRepository repo;

    public StockService(StockRepository repo) {
        this.repo = repo;
    }

    public List<StockResponse> getAll() {
        return repo.findAll().stream()
                .map(StockResponse::from)
                .toList();
    }

    public Optional<StockResponse> getBySymbol(String symbol) {
        return repo.findBySymbol(symbol.toUpperCase())
                .map(StockResponse::from);
    }
}