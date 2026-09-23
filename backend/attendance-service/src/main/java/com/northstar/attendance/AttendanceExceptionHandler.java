package com.northstar.attendance;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AttendanceExceptionHandler {
  @ExceptionHandler({StudentNotFoundException.class, AttendanceNotFoundException.class})
  public org.springframework.http.ResponseEntity<Map<String, Object>> notFound(RuntimeException exception) {
    return org.springframework.http.ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("timestamp", Instant.now(), "status", 404, "message", exception.getMessage()));
  }
}
