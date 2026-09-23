package com.northstar.auth;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @Column(nullable=false, unique=true) private String username;
  @Column(nullable=false) private String password;
  @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role;
  public User() {}
  public User(String username, String password, Role role) { this.username=username; this.password=password; this.role=role; }
  public Long getId(){return id;} public String getUsername(){return username;} public String getPassword(){return password;} public Role getRole(){return role;}
  public void setId(Long value){id=value;} public void setUsername(String value){username=value;} public void setPassword(String value){password=value;} public void setRole(Role value){role=value;}
  public enum Role { ADMIN, FACULTY, TEACHER }
}
