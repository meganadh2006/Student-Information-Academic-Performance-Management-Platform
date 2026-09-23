package com.northstar.auth;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthControllerTest {

  @Mock
  private UserRepository userRepository;

  @Mock
  private PasswordEncoder passwordEncoder;

  @Mock
  private JwtUtil jwtUtil;

  @InjectMocks
  private AuthController authController;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }

  @Test
  void testRegisterSuccess() {
    AuthController.Credentials credentials = new AuthController.Credentials("newuser", "password123", "ADMIN");
    when(userRepository.findByUsername("newuser")).thenReturn(Optional.empty());
    when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");
    when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));
    when(jwtUtil.generateToken(any(User.class))).thenReturn("mock-jwt-token");

    Map<String, String> response = authController.register(credentials);
    assertNotNull(response);
    assertEquals("mock-jwt-token", response.get("token"));
  }

  @Test
  void testRegisterDuplicateUserThrowsConflict() {
    AuthController.Credentials credentials = new AuthController.Credentials("existinguser", "password123", "ADMIN");
    User existingUser = new User("existinguser", "encodedPassword", User.Role.ADMIN);
    when(userRepository.findByUsername("existinguser")).thenReturn(Optional.of(existingUser));

    assertThrows(ResponseStatusException.class, () -> authController.register(credentials));
  }

  @Test
  void testLoginSuccess() {
    AuthController.Credentials credentials = new AuthController.Credentials("testuser", "password123", "ADMIN");
    User user = new User("testuser", "encodedPassword", User.Role.ADMIN);

    when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
    when(passwordEncoder.matches("password123", "encodedPassword")).thenReturn(true);
    when(jwtUtil.generateToken(user)).thenReturn("mock-jwt-token");

    Map<String, String> response = authController.login(credentials);
    assertEquals("mock-jwt-token", response.get("token"));
  }

  @Test
  void testLoginWrongPasswordThrowsUnauthorized() {
    AuthController.Credentials credentials = new AuthController.Credentials("testuser", "wrongpassword", "ADMIN");
    User user = new User("testuser", "encodedPassword", User.Role.ADMIN);

    when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
    when(passwordEncoder.matches("wrongpassword", "encodedPassword")).thenReturn(false);

    assertThrows(ResponseStatusException.class, () -> authController.login(credentials));
  }
}
