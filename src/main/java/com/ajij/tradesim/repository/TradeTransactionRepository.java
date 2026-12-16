package com.ajij.tradesim.repository;

import com.ajij.tradesim.entity.TradeTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TradeTransactionRepository extends JpaRepository<TradeTransaction, Long> {
    List<TradeTransaction> findByUserEmailOrderByCreatedAtDesc(String email);
}