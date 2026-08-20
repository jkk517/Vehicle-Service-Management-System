package com.app.security;
import java.util.HashMap;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.util.Map;
@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long jwtExpiration;

    // Generate JWT Token
    public String generateToken(UserDetails userDetails) {
    	     Map<String, Object> claims = new HashMap<>();
    	     String role = userDetails.getAuthorities()   
    	     .stream()
    	     .map(GrantedAuthority::getAuthority)
    		.findFirst()
    		.orElse("ROLE_CUSTOMER");
    	     
    	    claims.put("role", role); 
        return Jwts.builder()
        			.claims(claims)
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // Extract Username
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    // Validate Token
    public boolean isTokenValid(String token, UserDetails userDetails) {

        String username = extractUsername(token);

        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }
    //read the role
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }
    // Check Expiration
    public boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    // Extract Expiration Date
    public Date extractExpiration(String token) {

        return extractAllClaims(token).getExpiration();
    }

    // Extract All Claims
    public Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    
    // Secret Key
    private SecretKey getSignInKey() {

        byte[] keyBytes = Decoders.BASE64.decode(secretKey);

        return Keys.hmacShaKeyFor(keyBytes);
    }
}