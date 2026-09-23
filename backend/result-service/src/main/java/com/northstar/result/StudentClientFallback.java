package com.northstar.result;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Circuit-breaker fallback factory for {@link StudentClient} in the Result Service.
 *
 * When the Student Service is unreachable, Resilience4j opens the circuit
 * and calls this factory. The fallback returns {@code false} for {@code exists()},
 * causing the controller to throw a clean {@link RuntimeException} (student not found)
 * rather than an unhandled 500 error.
 */
@Component
public class StudentClientFallback implements FallbackFactory<StudentClient> {

  private static final Logger log = LoggerFactory.getLogger(StudentClientFallback.class);

  @Override
  public StudentClient create(Throwable cause) {
    log.warn("StudentClient circuit-breaker fallback triggered in Result Service: {}", cause.getMessage());
    return studentId -> {
      log.error("Student Service unavailable — rejecting result creation for student ID {}", studentId);
      return false;
    };
  }
}
