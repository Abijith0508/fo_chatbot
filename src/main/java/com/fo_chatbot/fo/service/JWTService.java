package com.fo_chatbot.fo.service;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService { 
    @Value("${jwt.secret}")
    private String secret;

    // public JWTService(){
    //     try{
    //         KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
    //         SecretKey sk = keyGen.generateKey();
    //         secret = Base64.getEncoder().encodeToString(sk.getEncoded());
    //     }
    //     catch (NoSuchAlgorithmException exp){
    //         throw new RuntimeException(exp);
    //     }
    // }


    public String generateToken(String username){
        Map<String,Object> claims = new HashMap<>();

        return Jwts.builder().claims()
            .add(claims)
            .subject(username)
            .issuedAt(new Date(System.currentTimeMillis()))
            .expiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 30))
            .and()
            .signWith(getKey())
            .compact();
    }

    private Key getKey(){
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String extractUsername(String token){
        return extractClaim(token, getSubject);
    }

    private <T> T extraClaim(String token, Function<Claims, T> claimResolver){
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }

    private Claims extractAllClaims(String token){
        return Jwts.parser().
    }

    public boolean validate(String token, UserDetails userdetails){
        return true;
    }
}
