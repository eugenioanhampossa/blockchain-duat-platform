package com.gestaoterras.application.user;

import com.gestaoterras.domain.user.User;

import java.time.Instant;
import java.util.UUID;

public interface TokenService {

    TokenPayload generateAccessToken(User user);

    TokenPayload generateRefreshToken(User user, String tokenId);

    ParsedToken parseAccessToken(String token);

    ParsedToken parseRefreshToken(String token);

    record TokenPayload(String token, Instant expiresAt) {
    }

    record ParsedToken(UUID userId, String username, String role, String tokenId, Instant expiresAt) {
    }
}

