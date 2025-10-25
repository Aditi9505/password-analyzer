package com.example.passwordchecker.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String passwordHash;
    private String strengthLabel;
    private int strengthScore;
    private LocalDateTime createdAt;

    public UserEntity() {}

    public UserEntity(String username, String passwordHash, String strengthLabel, int strengthScore) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.strengthLabel = strengthLabel;
        this.strengthScore = strengthScore;
        this.createdAt = LocalDateTime.now();
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getStrengthLabel() { return strengthLabel; }
    public void setStrengthLabel(String strengthLabel) { this.strengthLabel = strengthLabel; }
    public int getStrengthScore() { return strengthScore; }
    public void setStrengthScore(int strengthScore) { this.strengthScore = strengthScore; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
