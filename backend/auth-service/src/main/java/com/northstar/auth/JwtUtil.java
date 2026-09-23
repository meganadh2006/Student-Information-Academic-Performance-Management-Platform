package com.northstar.auth;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {

  private final SecretKey key;
  private final long expiration;

  public JwtUtil(
      @Value("${jwt.secret}") String secret,
      @Value("${jwt.expiration-ms}") long expiration) {
    // Use explicit UTF-8 charset — consistent with the API Gateway filter
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    this.expiration = expiration;
  }

  /** Generate a signed JWT containing the username (sub) and role claims. */
  public String generateToken(User user) {
    return Jwts.builder()
        .subject(user.getUsername())
        .claim("role", user.getRole().name())
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + expiration))
        .signWith(key)
        .compact();
  }

  /** Extract the username (subject) from a token. Throws if invalid. */
  public String username(String token) {
    return claims(token).getSubject();
  }

  /** Extract the role claim from a token. Throws if invalid. */
  public String role(String token) {
    return claims(token).get("role", String.class);
  }

  /** Return true only when the token signature is valid AND the token has not expired. */
  public boolean valid(String token) {
    try {
      return !claims(token).getExpiration().before(new Date());
    } catch (Exception e) {
      return false;
    }
  }

  // ── private helpers ──────────────────────────────────────────────────────

  private Claims claims(String token) {
    return Jwts.parser()
        .verifyWith(key)
        .build()
        .parseSignedClaims(token)
        .getPayload();
  }
}
