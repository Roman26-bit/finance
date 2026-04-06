package com.example.demo.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

@Component
public class JwtUtils {
    private final String SECRET_KEY = "my-super-secret-key-my-super-secret-key";

    public String buildToken(String userId , Role role){
        return Jwts.builder()
                .setSubject(userId)
                .claim("role" ,role.name())
                .claim("permissions",
                        role.getPermissions()
                                .stream()
                                .map(Enum::name)
                                .toList())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+60*60*1000))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    private Claims getClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String getUserId(String token){
        return getClaims(token).getSubject();
    }

    public String getRole(String token){
        return getClaims(token).get("role",String.class);
    }

    public List getPermissions(String token){
        return getClaims(token).get("permissions", List.class);
    }

    public boolean valid(String token){
        return !getClaims(token).getExpiration().before(new Date());
    }

}
