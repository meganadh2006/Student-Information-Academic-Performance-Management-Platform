package com.northstar.gateway;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.time.Instant;

/**
 * A simple IP-based sliding window rate limiter for the API Gateway.
 * Enforces a maximum of 60 requests per minute per IP address.
 */
@Component
public class RateLimitFilter implements GlobalFilter, Ordered {

    private final Map<String, TokenBucket> buckets = new ConcurrentHashMap<>();
    private static final int MAX_REQUESTS_PER_MINUTE = 60;
    
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String ip = exchange.getRequest().getRemoteAddress().getAddress().getHostAddress();
        
        TokenBucket bucket = buckets.computeIfAbsent(ip, k -> new TokenBucket(MAX_REQUESTS_PER_MINUTE, Duration.ofMinutes(1)));
        
        if (bucket.tryConsume()) {
            return chain.filter(exchange);
        } else {
            exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
            exchange.getResponse().getHeaders().add("Retry-After", "60");
            
            // Return structured JSON error
            String errorJson = String.format("{\"timestamp\":\"%s\",\"status\":429,\"error\":\"Too Many Requests\",\"message\":\"Rate limit exceeded. Please try again later.\"}", Instant.now().toString());
            exchange.getResponse().getHeaders().add("Content-Type", "application/json");
            byte[] bytes = errorJson.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            org.springframework.core.io.buffer.DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
            return exchange.getResponse().writeWith(Mono.just(buffer));
        }
    }

    @Override
    public int getOrder() {
        return -90; // Run after JWT filter, but before routing
    }

    private static class TokenBucket {
        private final int capacity;
        private final long refillDurationMillis;
        private int tokens;
        private long lastRefillTimestamp;

        public TokenBucket(int capacity, Duration refillDuration) {
            this.capacity = capacity;
            this.refillDurationMillis = refillDuration.toMillis();
            this.tokens = capacity;
            this.lastRefillTimestamp = System.currentTimeMillis();
        }

        public synchronized boolean tryConsume() {
            refill();
            if (tokens > 0) {
                tokens--;
                return true;
            }
            return false;
        }

        private void refill() {
            long now = System.currentTimeMillis();
            if (now - lastRefillTimestamp > refillDurationMillis) {
                tokens = capacity;
                lastRefillTimestamp = now;
            }
        }
    }
}
