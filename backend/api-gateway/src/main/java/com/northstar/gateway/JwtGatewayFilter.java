package com.northstar.gateway;

import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtGatewayFilter implements GlobalFilter, Ordered {
  private final SecretKey key;
  public JwtGatewayFilter(@Value("${jwt.secret}") String secret) { key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
  
  @Override 
  public Mono<Void> filter(ServerWebExchange exchange, org.springframework.cloud.gateway.filter.GatewayFilterChain chain) {
    String path = exchange.getRequest().getURI().getPath();
    if ("OPTIONS".equalsIgnoreCase(exchange.getRequest().getMethod().name()) || path.equals("/api/auth/login") || path.equals("/api/auth/register")) return chain.filter(exchange);
    String header = exchange.getRequest().getHeaders().getFirst("Authorization");
    if (header == null || !header.startsWith("Bearer ")) return reject(exchange);
    try {
      var claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(header.substring(7)).getPayload();
      String role = claims.get("role", String.class);
      if ("ADMIN".equals(role) || (isFaculty(role) && allowedForFaculty(path, exchange.getRequest().getMethod()))) return chain.filter(exchange);
      return forbidden(exchange);
    }
    catch (Exception ignored) { return reject(exchange); }
  }
  
  private boolean isFaculty(String role) { return "FACULTY".equals(role) || "TEACHER".equals(role); }
  
  private boolean allowedForFaculty(String path, HttpMethod method) {
    if (path.equals("/api/auth/register")) return false;
    if (path.startsWith("/api/students")) return method == HttpMethod.GET;
    if (path.startsWith("/api/attendance") || path.startsWith("/api/results")) return method == HttpMethod.GET || method == HttpMethod.POST || method == HttpMethod.PUT;
    return false;
  }
  
  private Mono<Void> reject(ServerWebExchange exchange) { 
    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED); 
    exchange.getResponse().getHeaders().add("WWW-Authenticate", "Bearer");
    return writeErrorJson(exchange, 401, "Unauthorized", "Invalid or missing Bearer token"); 
  }
  
  private Mono<Void> forbidden(ServerWebExchange exchange) { 
    exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN); 
    return writeErrorJson(exchange, 403, "Forbidden", "You do not have permission to access this resource"); 
  }
  
  private Mono<Void> writeErrorJson(ServerWebExchange exchange, int status, String error, String message) {
    String errorJson = String.format("{\"timestamp\":\"%s\",\"status\":%d,\"error\":\"%s\",\"message\":\"%s\"}", java.time.Instant.now().toString(), status, error, message);
    exchange.getResponse().getHeaders().add("Content-Type", "application/json");
    byte[] bytes = errorJson.getBytes(StandardCharsets.UTF_8);
    org.springframework.core.io.buffer.DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
    return exchange.getResponse().writeWith(Mono.just(buffer));
  }
  
  @Override public int getOrder() { return -100; }
}
