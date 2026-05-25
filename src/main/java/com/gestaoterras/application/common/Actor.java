package com.gestaoterras.application.common;

import com.gestaoterras.domain.user.Role;

import java.util.UUID;

public record Actor(UUID id, String username, Role role) {

    public boolean isSuperAdmin() {
        return role == Role.SUPER_ADMIN;
    }

    public boolean isSupervisor() {
        return role == Role.SUPERVISOR;
    }

    public boolean isTecnico() {
        return role == Role.TECNICO;
    }
}

