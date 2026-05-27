package com.gestaoterras.web.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "LoginRequest", description = "Credentials used to obtain JWT access and refresh tokens")
public record LoginRequest(
        @Schema(description = "Username used for authentication", example = "tecnico1")
        @NotBlank
        String username,
        @Schema(description = "User password", example = "Password123!")
        @NotBlank
        String password) {
}
