package com.codewithmosh.store.services;

import com.codewithmosh.store.dtos.UserDto;
import com.codewithmosh.store.dtos.UserRole;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

import javax.crypto.SecretKey;
import java.util.Date;

public class Jwt {
    private Claims claims;
    private SecretKey key;

    public Jwt(Claims claims, SecretKey key) {
        this.claims = claims;
        this.key = key;
    }

    public boolean isExpired() {
        try {
            return claims.getExpiration().before(new Date());
        } catch (JwtException ex) {
            return false;
        }

    }

    public UserDto getUserDto(String token) {
        var userId = getClaims(token).getSubject();
        var username = getClaims(token).get("name", String.class);
        var userEmail = getClaims(token).get("email", String.class);
        var userRole = getClaims(token).get("role", String.class);
        return new UserDto(userId, username, userEmail, UserRole.valueOf(userRole));
    }

    public String toString() {
        return Jwts.builder().claims(claims).signWith(key).compact();
    }


    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
