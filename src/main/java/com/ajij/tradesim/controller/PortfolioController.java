package com.ajij.tradesim.controller;

import com.ajij.tradesim.dto.PortfolioResponse;
import com.ajij.tradesim.dto.TradeHistoryResponse;
import com.ajij.tradesim.service.PortfolioService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PortfolioController {

    private final PortfolioService service;

    public PortfolioController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/portfolio")
    public PortfolioResponse portfolio(Authentication auth) {
        return service.getPortfolio(auth.getName());
    }

    @GetMapping("/trades/history")
    public List<TradeHistoryResponse> history(Authentication auth) {
        return service.getHistory(auth.getName());
    }
}