package com.healthcare.Utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtils {
    @Value("${spring.jwt.secret}")
    private String keys;
    public String createToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+(1000*60*60)))
                .signWith(SignatureAlgorithm.HS256,keys)
                .compact();
    }
    public Claims getClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(keys)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public String getEmail(String token){
        return getClaims(token).getSubject();
    }
    public Boolean validateTime(String token){
        return getClaims(token).getExpiration().after(new Date());
    }
    public Boolean validateUsers(String token, String email){
        return (getEmail(token).equals(email)) && (validateTime(token));
    }
}
