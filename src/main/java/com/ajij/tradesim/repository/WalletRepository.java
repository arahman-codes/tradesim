package com.ajij.tradesim.repository;

import com.ajij.tradesim.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {

    // Wallet.user.email se dhundhta hai
    Optional<Wallet> findByUserEmail(String email);
}