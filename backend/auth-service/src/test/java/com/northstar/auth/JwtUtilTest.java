package com.northstar.auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

  private JwtUtil jwtUtil;
  private final String secret = "test-secret-key-that-is-at-least-256-bits-long-for-hmac-sha-algorithm!";
  private final long expirationMs = 3600000; // 1 hour

  @BeforeEach
  void setUp() {
    jwtUtil = new JwtUtil(secret, expirationMs);
  }

  @Test
  void testGenerateAndValidateToken() {
    User user = new User();
    user.setId(1L);
    user.setUsername("admin");
    user.setPassword("hashedpassword");
    user.setRole(User.Role.ADMIN);

    String token = jwtUtil.generateToken(user);
    assertNotNull(token);
    assertFalse(token.isEmpty());

    assertTrue(jwtUtil.valid(token));
    assertEquals("admin", jwtUtil.username(token));
    assertEquals("ADMIN", jwtUtil.role(token));
  }

  @Test
  void testInvalidTokenReturnsFalse() {
    assertFalse(jwtUtil.valid("invalid.jwt.token"));
  }
}
