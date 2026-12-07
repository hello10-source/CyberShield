package com.cybershield.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "app_users")
public class AppUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String fullName;
    @Column(nullable = false)
    private String role = "USER";
    private LocalDateTime createdAt = LocalDateTime.now();

    public AppUser() {}
    public AppUser(String email, String password, String fullName, String role) {
        this.email=email; this.password=password; this.fullName=fullName; this.role=role;
    }
    public Long getId(){return id;}
    public String getEmail(){return email;}
    public void setEmail(String v){email=v;}
    public String getPassword(){return password;}
    public void setPassword(String v){password=v;}
    public String getFullName(){return fullName;}
    public void setFullName(String v){fullName=v;}
    public String getRole(){return role;}
    public void setRole(String v){role=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
