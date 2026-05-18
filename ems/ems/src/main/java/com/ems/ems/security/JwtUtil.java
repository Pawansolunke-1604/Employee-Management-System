package com.ems.ems.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

            // add secret key
    private final String SECRET ="mySuperSecretKeyForJwtThatIsAtLeast32BytesLong";

    private Key getSigningKey(){
        return Keys.hmacShaKeyFor(SECRET.getBytes());

    }
            // create generate token method
    public String generateToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+ 1000*60*60))
                .signWith(getSigningKey(),SignatureAlgorithm.HS256)
                .compact();
    }
            //extract username from token
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
            // Extract claim method
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
        // checks token is valid or not
    public boolean isTokenValid(String token, String email) {
        final String extractedEmail = extractUsername(token);
        return (extractedEmail.equals(email) && !isTokenExpired(token));
    }

    // check expiration of token
    private boolean isTokenExpired(String token) {
        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }






}
