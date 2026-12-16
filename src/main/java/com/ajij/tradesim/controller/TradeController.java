package com.ajij.tradesim.controller;

import com.ajij.tradesim.dto.TradeRequest;
import com.ajij.tradesim.dto.TradeResponse;
import com.ajij.tradesim.service.TradeService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeService service;

    public TradeController(TradeService service) {
        this.service = service;
    }

    @PostMapping("/buy")
    public TradeResponse buy(Authentication auth, @Valid @RequestBody TradeRequest req) {
        return service.buy(auth.getName(), req);
    }

    @PostMapping("/sell")
    public TradeResponse sell(Authentication auth, @Valid @RequestBody TradeRequest req) {
        return service.sell(auth.getName(), req);
    }
}