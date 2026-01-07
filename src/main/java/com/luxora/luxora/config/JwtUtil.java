package com.luxora.luxora.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // Kam se kam 256-bit key honi chahiye
    private final String SECRET_STRING = "Luxora_Event_Management_System_Very_Secret_Key_1234567890";
    private final Key key = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 24 hours
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
}