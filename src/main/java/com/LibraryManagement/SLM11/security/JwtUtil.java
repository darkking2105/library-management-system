package com.LibraryManagement.SLM11.security;

// ================================================================
// CONCEPT: JWT Authentication — token generation and validation with role in claims
// CONCEPT: Spring Boot Configuration — @Value("${jwt.secret}") from application.yaml
// ================================================================

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);

    @Value("${jwt.secret:defaultSecretKeyForDemoOnlyChangeInProductionMinimum32Characters}")
    private String secret;

    @Value("${jwt.expiration:86400000}")
    private long expiration;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String email, String role, Long referenceId) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expiration);
        String token = Jwts.builder()
                .subject(email)
                .claim("role", role)
                .claim("refId", referenceId != null ? referenceId : 0)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(getSigningKey())
                .compact();
        logger.debug("Generated JWT for email={} role={}", email, role);
        return token;
    }

    public String getEmailFromToken(String token) {
        return Jwts.parser().verifyWith(getSigningKey()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }

    public String getRoleFromToken(String token) {
        return (String) Jwts.parser().verifyWith(getSigningKey()).build()
                .parseSignedClaims(token).getPayload().get("role");
    }

    public Long getReferenceIdFromToken(String token) {
        Object ref = Jwts.parser().verifyWith(getSigningKey()).build()
                .parseSignedClaims(token).getPayload().get("refId");
        if (ref == null) return null;
        long v = ((Number) ref).longValue();
        return v == 0 ? null : v;
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token);
            return true;
        } catch (JwtException e) {
            logger.warn("Invalid JWT: {}", e.getMessage());
            return false;
        }
    }
}
