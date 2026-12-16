package com.ajij.tradesim.service;

import com.ajij.tradesim.entity.Stock;
import com.ajij.tradesim.repository.StockRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.scheduling.annotation.EnableScheduling;   // import ke saath

@EnableScheduling   // @SpringBootApplication ke neeche
@Component
public class PriceSimulator {

    private final StockRepository repo;

    public PriceSimulator(StockRepository repo) {
        this.repo = repo;
    }

    @Scheduled(fixedRate = 5000)   // har 5 second
    public void updatePrices() {
        List<Stock> stocks = repo.findAll();

        for (Stock stock : stocks) {
            // -1% se +1% ke beech random change
            double change = ThreadLocalRandom.current().nextDouble(-0.01, 0.01);

            BigDecimal newPrice = stock.getCurrentPrice()
                    .multiply(BigDecimal.valueOf(1 + change))
                    .setScale(2, RoundingMode.HALF_UP);

            stock.setCurrentPrice(newPrice);
        }

        repo.saveAll(stocks);
    }
}