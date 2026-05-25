package com.gestaoterras.domain.user;

import java.time.Instant;
import java.util.UUID;

public class User {

    private UUID id;
    private String username;
    private String email;
    private String fullName;
    private String passwordHash;
    private Role role;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;

    public User(UUID id,
                String username,
                String email,
                String fullName,
                String passwordHash,
                Role role,
                boolean active,
                Instant createdAt,
                Instant updatedAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.passwordHash = passwordHash;
        this.role = role;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static User create(String username,
                              String email,
                              String fullName,
                              String passwordHash,
                              Role role) {
        Instant now = Instant.now();
        return new User(UUID.randomUUID(), username, email, fullName, passwordHash, role, true, now, now);
    }

    public UUID getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void touch() {
        this.updatedAt = Instant.now();
    }
}

