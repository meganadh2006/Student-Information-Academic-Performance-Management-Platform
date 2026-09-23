package com.northstar.result;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * OpenFeign client for inter-service communication with the Student Service.
 *
 * <ul>
 *   <li>Service name resolved via Eureka — no hardcoded URL.</li>
 *   <li>JWT is forwarded by {@link FeignConfig.JwtForwardingInterceptor}.</li>
 *   <li>If Student Service is down, {@link StudentClientFallback} returns false
 *       so the controller can produce a clean error response.</li>
 * </ul>
 */
@FeignClient(
    name = "STUDENT-SERVICE",
    configuration = FeignConfig.class,
    fallbackFactory = StudentClientFallback.class
)
public interface StudentClient {

  /**
   * Verifies that a student with the given ID exists.
   * Returns {@code false} via fallback when the service is unavailable.
   */
  @GetMapping("/api/students/{id}/exists")
  boolean exists(@PathVariable("id") Long id);
}
