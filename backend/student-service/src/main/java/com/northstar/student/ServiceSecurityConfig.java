package com.northstar.student;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

@Configuration @EnableWebSecurity
public class ServiceSecurityConfig {
  @Bean SecurityFilterChain security(HttpSecurity http, JwtFilter jwt) throws Exception { return http.csrf(c -> c.disable()).sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a -> a.requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html", "/actuator/**", "/error", "/api/students/**").permitAll().anyRequest().denyAll()).addFilterBefore(jwt, UsernamePasswordAuthenticationFilter.class).build(); }
  @Bean JwtFilter jwtFilter(@Value("${jwt.secret}") String secret) { return new JwtFilter(secret); }
  static class JwtFilter extends OncePerRequestFilter { private final SecretKey key; JwtFilter(String secret){key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));}
    @Override protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain chain)throws ServletException,IOException { String h=request.getHeader("Authorization"); if(h!=null&&h.startsWith("Bearer ")) try { var c=Jwts.parser().verifyWith(key).build().parseSignedClaims(h.substring(7)).getPayload(); String role=c.get("role",String.class); if(role!=null) { var auth=new UsernamePasswordAuthenticationToken(c.getSubject(),null,List.of(new SimpleGrantedAuthority("ROLE_"+role))); org.springframework.security.core.context.SecurityContextHolder.getContext().setAuthentication(auth); } } catch(Exception ignored) {} chain.doFilter(request,response); }
  }
}
