package com.ajij.tradesim.controller;

import com.ajij.tradesim.dto.StockResponse;
import com.ajij.tradesim.service.StockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/stocks")
public class StockController {

    private final StockService service;

    public StockController(StockService service) {
        this.service = service;
    }

    @GetMapping
    public List<StockResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{symbol}")
    public ResponseEntity<StockResponse> getOne(@PathVariable String symbol) {
        return service.getBySymbol(symbol)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}