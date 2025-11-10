package com.example.multitenant.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final Key key = Keys.hmacShaKeyFor("replace_this_with_very_long_secret_key_which_is_safe".getBytes());
    private final long validityMs = 1000 * 60 * 60 * 24; // 24h

    public String generateToken(String email, String tenant, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("tenant", tenant)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + validityMs))
                .signWith(key)
                .compact();
    }

    public Jws<Claims> validateToken(String token) throws JwtException {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }
}
