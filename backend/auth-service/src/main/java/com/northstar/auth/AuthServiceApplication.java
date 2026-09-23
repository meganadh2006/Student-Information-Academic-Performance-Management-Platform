package com.northstar.auth;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class AuthServiceApplication {
  public static void main(String[] args) { SpringApplication.run(AuthServiceApplication.class, args); }

  @Bean
  public CommandLineRunner seedUsers(UserRepository users, PasswordEncoder encoder) {
    return args -> {
      if (users.findByUsername("admin").isEmpty()) {
        users.save(new User("admin", encoder.encode("admin123"), User.Role.ADMIN));
      }
      if (users.findByUsername("teacher").isEmpty()) {
        users.save(new User("teacher", encoder.encode("teacher123"), User.Role.FACULTY));
      }
    };
  }
}
