package com.northstar.result;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * Feign client configuration for the Result Service.
 *
 * Registers a RequestInterceptor that forwards the incoming JWT
 * Authorization header to downstream inter-service calls (Student Service).
 */
@Configuration
public class FeignConfig {

  @Bean
  RequestInterceptor jwtForwardingInterceptor() {
    return new JwtForwardingInterceptor();
  }

  /**
   * Copies the Authorization header from the current incoming HTTP request
   * into every outgoing Feign request.
   */
  static class JwtForwardingInterceptor implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate template) {
      var requestAttributes = RequestContextHolder.getRequestAttributes();
      if (requestAttributes instanceof ServletRequestAttributes servletAttributes) {
        String authHeader = servletAttributes.getRequest().getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
          template.header("Authorization", authHeader);
        }
      }
    }
  }
}
