package com.silasadinoyi.workflow_automation.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

import java.security.Key;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    // 🔐 Secure key — replace with a stable secret from env for production
    private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 3600000; // 1 hour

    /**
     * Generate a JWT token with claims
     */
    public static String generateToken(String subject, Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY)
                .compact();
    }

    /**
     * Validate and parse token (returns the Claims body)
     */
    public static Claims validateAndExtractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Extract raw token from Authorization header
     */
    public static String extractToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }

    /**
     * Extract the Client ID (JWT subject)
     */
    public static String extractClientId(String token) {
        return validateAndExtractClaims(token).getSubject();
    }

    /**
     * Extract Claims directly from HttpServletRequest (safe helper)
     */
    public static Claims extractClaims(HttpServletRequest request) {
        String token = extractToken(request);
        if (token == null) return null;

        try {
            return validateAndExtractClaims(token);
        } catch (JwtException e) {
            return null; // invalid or expired token
        }
    }
}
