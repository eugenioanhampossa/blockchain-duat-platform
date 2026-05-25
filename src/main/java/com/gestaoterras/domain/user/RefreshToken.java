package com.gestaoterras.domain.user;

import java.time.Instant;
import java.util.UUID;

public class RefreshToken {

    private UUID id;
    private UUID userId;
    private String tokenId;
    private Instant expiresAt;
    private Instant revokedAt;
    private Instant createdAt;

    public RefreshToken(UUID id, UUID userId, String tokenId, Instant expiresAt, Instant revokedAt, Instant createdAt) {
        this.id = id;
        this.userId = userId;
        this.tokenId = tokenId;
        this.expiresAt = expiresAt;
        this.revokedAt = revokedAt;
        this.createdAt = createdAt;
    }

    public static RefreshToken issue(UUID userId, String tokenId, Instant expiresAt) {
        Instant now = Instant.now();
        return new RefreshToken(UUID.randomUUID(), userId, tokenId, expiresAt, null, now);
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getTokenId() {
        return tokenId;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public Instant getRevokedAt() {
        return revokedAt;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public boolean isActiveAt(Instant instant) {
        return revokedAt == null && expiresAt.isAfter(instant);
    }

    public void revoke() {
        this.revokedAt = Instant.now();
    }
}

