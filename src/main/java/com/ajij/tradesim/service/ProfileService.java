package com.ajij.tradesim.service;

import com.ajij.tradesim.dto.ProfileResponse;
import com.ajij.tradesim.entity.User;
import com.ajij.tradesim.entity.Wallet;
import com.ajij.tradesim.repository.UserRepository;
import com.ajij.tradesim.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public ProfileResponse getProfile(String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        Wallet wallet = walletRepository.findByUserEmail(email).orElseThrow();
        return new ProfileResponse(user.getFullName(), user.getEmail(), wallet.getBalance());
    }
}