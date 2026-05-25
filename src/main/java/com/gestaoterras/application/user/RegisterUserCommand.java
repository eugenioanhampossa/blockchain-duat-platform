package com.gestaoterras.application.user;

import com.gestaoterras.domain.user.Role;

public record RegisterUserCommand(String username,
                                  String email,
                                  String fullName,
                                  String password,
                                  Role role) {
}

