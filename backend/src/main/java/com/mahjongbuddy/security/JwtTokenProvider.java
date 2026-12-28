package com.mahjongbuddy.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtTokenProvider {
   private final SecretKey key;
   private final long validityMs;

   public JwtTokenProvider(SecretKey jwtSigningKey, @Value("${jwt.expire}") long validityMs) {
       this.key = jwtSigningKey;
       this.validityMs = validityMs;
   }

// 依 userId + nickname 簽發 JWT

   public String createToken(Long userId, String nickname) {
       Date now = new Date();
       Date expiry = new Date(now.getTime() + validityMs);
       return Jwts.builder()
               .setSubject(userId.toString())
               .claim("nick", nickname)
               .setIssuedAt(now)
               .setExpiration(expiry)
               .signWith(key, SignatureAlgorithm.HS256)
               .compact();
   }

// 驗證 JWT 是否有效(未過期)
   public boolean validateToken(String token) {
       try {
           Jwts.parserBuilder()
               .setSigningKey(key)
               .build()
               .parseClaimsJws(token);
           return true;
       } catch (JwtException | IllegalArgumentException e) {
           return false;
       }
   }
//  從 JWT 取得 userId

   public Long getUserId(String token) {
       Claims claims = Jwts.parserBuilder()
                           .setSigningKey(key)
                           .build()
                           .parseClaimsJws(token)
                           .getBody();
       return Long.parseLong(claims.getSubject());
   }
}
