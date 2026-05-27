package com.gestaoterras.web.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "RefreshTokenRequest", description = "Payload used to refresh an expired access token")
public record RefreshTokenRequest(
        @Schema(description = "Refresh token issued during login", example = "eyJhbGciOiJIUzI1NiJ9.refresh.token")
        @NotBlank
        String refreshToken) {
}
