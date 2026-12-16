package com.ajij.tradesim.repository;

import com.ajij.tradesim.entity.Holding;
import com.ajij.tradesim.entity.Stock;
import com.ajij.tradesim.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface HoldingRepository extends JpaRepository<Holding, Long> {
    Optional<Holding> findByUserAndStock(User user, Stock stock);
    List<Holding> findByUserEmail(String email);
}