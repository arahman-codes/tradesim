package com.ajij.tradesim.service;

import com.ajij.tradesim.dto.AuthResponse;
import com.ajij.tradesim.dto.LoginRequest;
import com.ajij.tradesim.dto.RegisterRequest;
import com.ajij.tradesim.entity.User;
import com.ajij.tradesim.entity.Wallet;
import com.ajij.tradesim.exception.EmailAlreadyExistsException;
import com.ajij.tradesim.repository.UserRepository;
import com.ajij.tradesim.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Value("${app.wallet.starting-balance}")
    private BigDecimal startingBalance;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        User user = User.builder()
                .fullName(request.fullName().trim())
                .email(email)
                .password(passwordEncoder.encode(request.password()))
                .build();

        Wallet wallet = Wallet.builder()
                .user(user)
                .balance(startingBalance)
                .build();
        user.setWallet(wallet);

        userRepository.save(user); // cascade se wallet bhi save ho jayega

        String token = jwtService.generateToken(email);
        return new AuthResponse(token, "Bearer", email, user.getFullName());
    }

    public AuthResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();

        // Galat password/email ho toh BadCredentialsException aayega (handler 401 bhej dega)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, request.password()));

        User user = userRepository.findByEmail(email).orElseThrow();
        String token = jwtService.generateToken(email);
        return new AuthResponse(token, "Bearer", email, user.getFullName());
    }
}