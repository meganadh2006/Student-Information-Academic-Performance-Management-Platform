package com.northstar.attendance;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Circuit-breaker fallback factory for {@link StudentClient}.
 *
 * When the Student Service is unreachable or returns an error,
 * Resilience4j opens the circuit and calls this factory instead of
 * propagating a raw connection exception. The fallback returns {@code false}
 * for {@code exists()}, which causes the controller to throw a clean
 * {@link StudentNotFoundException} rather than an unhandled 500 error.
 */
@Component
public class StudentClientFallback implements FallbackFactory<StudentClient> {

  private static final Logger log = LoggerFactory.getLogger(StudentClientFallback.class);

  @Override
  public StudentClient create(Throwable cause) {
    log.warn("StudentClient circuit-breaker fallback triggered: {}", cause.getMessage());
    return studentId -> {
      // Safely fail: signal that the student cannot be confirmed as existing
      log.error("Student Service unavailable — rejecting request for student ID {}", studentId);
      return false;
    };
  }
}
