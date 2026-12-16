package com.ajij.tradesim.config;

import com.ajij.tradesim.entity.Stock;
import com.ajij.tradesim.repository.StockRepository;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;

@Component
public class StockSeeder implements CommandLineRunner {

    private final StockRepository repo;

    public StockSeeder(StockRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;   // restart pe duplicate na bane

        repo.saveAll(List.of(
                new Stock("TCS", "Tata Consultancy Services", new BigDecimal("3500.00")),
                new Stock("INFY", "Infosys", new BigDecimal("1500.00")),
                new Stock("RELIANCE", "Reliance Industries", new BigDecimal("1400.00")),
                new Stock("WIPRO", "Wipro", new BigDecimal("250.00")),
                new Stock("HCLTECH", "HCL Technologies", new BigDecimal("1600.00")),
                new Stock("HDFCBANK", "HDFC Bank", new BigDecimal("950.00")),
                new Stock("ICICIBANK", "ICICI Bank", new BigDecimal("1350.00")),
                new Stock("SBIN", "State Bank of India", new BigDecimal("900.00"))
        ));
    }
}