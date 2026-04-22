package com.bms.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {
    @Value("${app.jwt.secret}")   private String secret;
    @Value("${app.jwt.expiration-ms}") private long expMs;

    private Key key() { return Keys.hmacShaKeyFor(secret.getBytes()); }

    public String generate(Authentication auth) {
        UserDetailsImpl u = (UserDetailsImpl) auth.getPrincipal();
        return Jwts.builder().setSubject(u.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + expMs))
            .signWith(key(), SignatureAlgorithm.HS256).compact();
    }
    public String getEmail(String token) {
        return Jwts.parserBuilder().setSigningKey(key()).build()
            .parseClaimsJws(token).getBody().getSubject();
    }
    public boolean validate(String token) {
        try { Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token); return true; }
        catch (Exception e) { return false; }
    }
}
