package org.example.pb.common;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtHelper {
    public final Key secretKey;

    @Value("${AccessTokenExpire}")
    public Long AccessTokenExpire;

    @Value("${RefreshTokenExpire}")
    public Long RefreshTokenExpire;



    public JwtHelper(@Value("${jwt_secret}") String secret) {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateAccessToken(String email, String role,Long currentUserId) {
        return Jwts.builder()
                .subject(email)
                .claim("email", email)
                .claim("role",role)
                .claim("id",currentUserId.toString())
                .claim("access",true)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + AccessTokenExpire))
                .signWith(secretKey)
                .compact();
    }

    public String generateRefreshToken(Long currentUserId){
        return Jwts.builder()
                .subject(currentUserId.toString())
                .claim("id",currentUserId)
                .claim("access",false)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + RefreshTokenExpire))
                .signWith(secretKey)
                .compact();
    }

    public Claims getClaimsFromToken(String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return Jwts.parser()
                .verifyWith((SecretKey) secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }



}

