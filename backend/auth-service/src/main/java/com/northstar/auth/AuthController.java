package com.northstar.auth;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UserRepository users;
  private final PasswordEncoder passwords;
  private final JwtUtil jwt;

  public AuthController(UserRepository users, PasswordEncoder passwords, JwtUtil jwt) {
    this.users = users;
    this.passwords = passwords;
    this.jwt = jwt;
  }

  /** Register a new user account and return a signed JWT. */
  @PostMapping("/register")
  public Map<String, String> register(@Valid @RequestBody Credentials request) {
    if (users.findByUsername(request.username()).isPresent()) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already registered");
    }
    User.Role role = roleOf(request.role());
    User user = users.save(new User(request.username(), passwords.encode(request.password()), role));
    return Map.of("token", jwt.generateToken(user));
  }

  /** Authenticate and return a signed JWT. */
  @PostMapping("/login")
  public Map<String, String> login(@Valid @RequestBody Credentials request) {
    User user = users.findByUsername(request.username())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));
    if (!passwords.matches(request.password(), user.getPassword())) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
    }
    if (request.role() != null && !request.role().isBlank() && user.getRole() != roleOf(request.role())) {
      throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Select the correct login type for this account");
    }
    return Map.of("token", jwt.generateToken(user));
  }

  /**
   * Refresh a valid, non-expired JWT.
   * Accepts the current token in the Authorization header and returns a new
   * token with a fresh expiry. Useful for keeping sessions alive without
   * forcing the user to re-enter credentials.
   */
  @PostMapping("/refresh")
  public Map<String, String> refresh(@RequestHeader("Authorization") String authHeader) {
    String token = extractBearer(authHeader);
    if (!jwt.valid(token)) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token is invalid or has already expired");
    }
    String username = jwt.username(token);
    User user = users.findByUsername(username)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User account not found"));
    return Map.of("token", jwt.generateToken(user));
  }

  /**
   * Validate a JWT and return the embedded principal information.
   * Useful for debugging, health-checks, and inter-service verification.
   */
  @GetMapping("/validate")
  public Map<String, Object> validate(@RequestHeader("Authorization") String authHeader) {
    String token = extractBearer(authHeader);
    if (!jwt.valid(token)) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token is invalid or has expired");
    }
    return Map.of(
        "valid", true,
        "username", jwt.username(token),
        "role", jwt.role(token),
        "checkedAt", Instant.now().toString()
    );
  }

  // ── Global error handler for this controller ──────────────────────────────

  @ExceptionHandler(ResponseStatusException.class)
  @ResponseStatus
  public Map<String, Object> handleError(ResponseStatusException ex) {
    return Map.of(
        "timestamp", Instant.now().toString(),
        "status", ex.getStatusCode().value(),
        "error", ex.getReason() != null ? ex.getReason() : ex.getMessage()
    );
  }

  // ── Private helpers ────────────────────────────────────────────────────────

  private String extractBearer(String header) {
    if (header == null || !header.startsWith("Bearer ")) {
      throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Authorization header must use Bearer scheme");
    }
    return header.substring(7);
  }

  private User.Role roleOf(String value) {
    try {
      return User.Role.valueOf(value == null ? "FACULTY" : value.trim().toUpperCase());
    } catch (IllegalArgumentException exception) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role must be ADMIN, FACULTY, or TEACHER");
    }
  }

  public record Credentials(@NotBlank String username, @NotBlank String password, String role) {}
}
