package com.ajij.tradesim.controller;

import com.ajij.tradesim.dto.ProfileResponse;
import com.ajij.tradesim.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/me")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    // Protected endpoint: sirf valid JWT ke saath chalega. JWT test karne ke liye perfect.
    @GetMapping
    public ProfileResponse me(Authentication authentication) {
        return profileService.getProfile(authentication.getName());
    }
}