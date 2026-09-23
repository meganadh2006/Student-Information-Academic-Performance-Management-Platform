package com.northstar.result;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ResultExceptionHandler {

  @ExceptionHandler(RuntimeException.class)
  public org.springframework.http.ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException exception) {
    if (exception.getMessage() != null && (exception.getMessage().contains("not found") || exception.getMessage().contains("unavailable"))) {
      return org.springframework.http.ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
          "timestamp", Instant.now(),
          "status", 404,
          "message", exception.getMessage()
      ));
    }
    
    return org.springframework.http.ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
        "timestamp", Instant.now(),
        "status", 500,
        "message", exception.getMessage()
    ));
  }
}
