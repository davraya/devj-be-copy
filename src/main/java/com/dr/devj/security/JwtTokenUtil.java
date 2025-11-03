package com.dr.devj.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.security.Keys;
import java.security.Key;


import java.util.Base64;
import java.util.Date;

@Component
public class JwtTokenUtil {

    // Replace with a random 32-character string (or longer)
    private static final String RAW_SECRET = "4D!xZz2oVk9q@8rNpL7Q3#tUjwAYbHsM";
    private static final String SECRET_KEY = Base64.getEncoder().encodeToString(RAW_SECRET.getBytes());


    public String generateToken(String username, String role) {
        Key key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET_KEY));

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }




    // Validate a JWT token
    public boolean validateToken(String token) {
        try {
            // Parse the token
            Jwts.parserBuilder()
                    .setSigningKey(Decoders.BASE64.decode(SECRET_KEY)) // Ensure secret is decoded properly
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Extract all claims from the token
    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(Decoders.BASE64.decode(SECRET_KEY))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
