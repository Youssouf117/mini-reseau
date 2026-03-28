package com.test1.Springboot_Api.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    private final Key SECRET_KEY = Keys.hmacShaKeyFor(
            "mySuperSecretKeyForJwtToken123456789123456".getBytes()
    );

    // Générer le token
    public String generateToken(String email){

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*60))
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256)
                .compact();
    }

    // Extraire les informations du token
    private Claims extractClaims(String token){

        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    // Extraire l'email
    public String extractEmail(String token){

        return extractClaims(token).getSubject();
    }

    // Vérifier si le token est valide
    public boolean isTokenValid(String token, String email){

        String tokenEmail = extractEmail(token);

        return tokenEmail.equals(email);
    }

}