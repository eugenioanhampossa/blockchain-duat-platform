package com.gestaoterras.application.user;

import java.time.Instant;

public record AuthTokens(String accessToken, String refreshToken, Instant accessTokenExpiresAt,
                         Instant refreshTokenExpiresAt) {
}

