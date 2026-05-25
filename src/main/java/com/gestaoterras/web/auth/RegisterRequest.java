package com.gestaoterras.web.auth;

import com.gestaoterras.domain.user.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(@NotBlank @Size(max = 120) String username,
                              @NotBlank @Email @Size(max = 180) String email,
                              @NotBlank @Size(max = 180) String fullName,
                              @NotBlank @Size(min = 8, max = 120) String password,
                              Role role) {
}

