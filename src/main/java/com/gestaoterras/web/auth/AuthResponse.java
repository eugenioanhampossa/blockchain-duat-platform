package com.gestaoterras.web.auth;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "AuthResponse", description = "JWT authentication result with token expirations and current user data")
public record AuthResponse(
        @Schema(description = "JWT access token", example = "eyJhbGciOiJIUzI1NiJ9.access.token")
        String accessToken,
        @Schema(description = "Refresh token used to obtain a new access token", example = "eyJhbGciOiJIUzI1NiJ9.refresh.token")
        String refreshToken,
        @Schema(description = "UTC instant when the access token expires")
        Instant accessTokenExpiresAt,
        @Schema(description = "UTC instant when the refresh token expires")
        Instant refreshTokenExpiresAt,
        @Schema(description = "Authenticated user profile")
        UserResponse user) {
}
