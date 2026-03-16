package com.banklab.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue
    @Column(name = "id", columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;
    @Column(name="username", nullable=false, unique=true)
    private String username;
    @Column(name="password_hash", nullable=false)
    private String passwordHash;
    @Column(name="status", nullable=false)
    private String status;
    @Column(name="created_at", nullable=false)
    private OffsetDateTime createdAt;

    public User() {
    }

    public User(UUID id, String username, String passwordHash, String status, OffsetDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }


    /// method for registration to JPA fill date automatically
    @PrePersist
     void onCreate() {

        if(this.createdAt==null){
            this.createdAt = OffsetDateTime.now();
        }
    }
}
