package com.pluralsight.northwindapi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

// makes a token at login, and reads it again on every later request
@Component
public class JwtUtil {

    // Practice only: a real app keeps its secret out of the code, like ${DB_PASSWORD}
    private static final String SECRET = "practice-secret-key-for-class-only-not-for-a-real-app";
    private static final long ONE_DAY = 24L * 60 * 60 * 1000; // in milliseconds

    public String createToken(String username, String role) {
        Date now = new Date();

        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + ONE_DAY))
                .signWith(getKey())
                .compact();
    }

    // what's inside the token, or null when it's fake, changed or expired
    public Claims readToken(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(getKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }
}
