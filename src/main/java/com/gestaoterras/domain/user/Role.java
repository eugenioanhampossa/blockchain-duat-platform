package com.gestaoterras.domain.user;

public enum Role {
    CIDADAO,
    TECNICO,
    SUPERVISOR,
    SUPER_ADMIN;

    public String authority() {
        return "ROLE_" + name();
    }
}

