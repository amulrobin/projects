package com.example.libraryManagementApi.utils;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    private final String SECRET="Marvel counts among its characters such well-known superheroes as Spider-Man, Wolverine, Iron Man, Captain America, Hulk, Thor, Doctor Strange, Daredevil, Black Panther, and Captain Marvel, as well as popular superhero teams such as the Avengers, X-Men, Fantastic Four, and Guardians of the Galaxy";
    private final long EXPIRATION =1000*60*60*10; //10 hours
    private final Key scecretKey=Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));


    public String generateToken(String email) {
        return Jwts.builder()
        .setSubject(email)
        .setIssuedAt(new Date(System.currentTimeMillis()))
        .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION))
        .signWith(scecretKey,SignatureAlgorithm.HS256)
        .compact();
    }

    public String extractEmail(String token){
        return Jwts.parserBuilder()
        .setSigningKey(scecretKey)
        .build()
        .parseClaimsJws(token)
        .getBody()
        .getSubject();
    }

    public boolean validationToken(String token){
        try{       
            extractEmail(token); 
            return true;

        }catch(JwtException exception){
            return false;
        }
    }

}
