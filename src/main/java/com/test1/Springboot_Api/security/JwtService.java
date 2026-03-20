package com.test1.Springboot_Api.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    private final String SECRET_KEY = "my_secret_key_123456";

    // Générer le token
    public String generateToken(String email){

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*60))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    // Extraire les informations du token
    private Claims extractClaims(String token){

        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .build()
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