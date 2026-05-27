package com.gestaoterras.web.auth;

import com.gestaoterras.domain.user.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(name = "RegisterRequest", description = "Payload used to register a new platform user")
public record RegisterRequest(
        @Schema(description = "Unique username used for authentication", example = "tecnico1")
        @NotBlank
        @Size(max = 120)
        String username,
        @Schema(description = "User email address", example = "tecnico1@test.com")
        @NotBlank
        @Email
        @Size(max = 180)
        String email,
        @Schema(description = "Full display name", example = "Tecnico One")
        @NotBlank
        @Size(max = 180)
        String fullName,
        @Schema(description = "Raw password before hashing", example = "Password123!")
        @NotBlank
        @Size(min = 8, max = 120)
        String password,
        @Schema(description = "Requested user role. Public registration defaults to TECNICO when omitted", example = "SUPERVISOR")
        Role role) {
}
