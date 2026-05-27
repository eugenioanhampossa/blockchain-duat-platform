package com.gestaoterras.web.auth;

import com.gestaoterras.domain.user.Role;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(name = "UserResponse", description = "User profile data exposed by the API")
public record UserResponse(
        @Schema(description = "User identifier")
        UUID id,
        @Schema(description = "Unique username", example = "tecnico1")
        String username,
        @Schema(description = "User email address", example = "tecnico1@test.com")
        String email,
        @Schema(description = "Full display name", example = "Tecnico One")
        String fullName,
        @Schema(description = "Assigned user role", example = "TECNICO")
        Role role,
        @Schema(description = "Indicates whether the account is active", example = "true")
        boolean active,
        @Schema(description = "UTC timestamp when the user account was created")
        Instant createdAt) {
}
