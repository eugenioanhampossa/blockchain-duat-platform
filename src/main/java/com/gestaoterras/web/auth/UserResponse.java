package com.gestaoterras.web.auth;

import com.gestaoterras.domain.user.Role;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(UUID id,
                           String username,
                           String email,
                           String fullName,
                           Role role,
                           boolean active,
                           Instant createdAt) {
}

