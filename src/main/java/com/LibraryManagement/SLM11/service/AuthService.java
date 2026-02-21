package com.LibraryManagement.SLM11.service;

import com.LibraryManagement.SLM11.dto.AuthResponse;
import com.LibraryManagement.SLM11.model.AppUser;
import com.LibraryManagement.SLM11.repository.AppUserRepository;
import com.LibraryManagement.SLM11.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Optional<AuthResponse> login(String email, String password) {
        logger.info("Login attempt for email: {}", email);
        Optional<AppUser> userOpt = appUserRepository.findByEmail(email);
        if (userOpt.isEmpty()) {
            logger.warn("Login failed: user not found for email={}", email);
            return Optional.empty();
        }
        AppUser user = userOpt.get();
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            logger.warn("Login failed: invalid password for email={}", email);
            return Optional.empty();
        }
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole(), user.getReferenceId());
        logger.info("Login successful for email={} role={}", email, user.getRole());
        return Optional.of(new AuthResponse(token, user.getEmail(), user.getRole(), user.getReferenceId()));
    }
}
