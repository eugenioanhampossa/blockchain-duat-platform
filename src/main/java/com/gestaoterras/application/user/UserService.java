package com.gestaoterras.application.user;

import com.gestaoterras.domain.exception.UserAlreadyExistsException;
import com.gestaoterras.domain.exception.ForbiddenOperationException;
import com.gestaoterras.domain.user.Role;
import com.gestaoterras.domain.user.User;
import com.gestaoterras.domain.user.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerPublicTecnico(RegisterUserCommand command) {
        Role role = command.role() == null ? Role.TECNICO : command.role();
        if (role != Role.TECNICO) {
            throw new ForbiddenOperationException("Public registration is only available for TECNICO");
        }
        return createUser(command.username(), command.email(), command.fullName(), command.password(), role);
    }

    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public User registerPrivilegedUser(RegisterUserCommand command) {
        Role role = command.role() == null ? Role.TECNICO : command.role();
        return createUser(command.username(), command.email(), command.fullName(), command.password(), role);
    }

    public User bootstrapSuperAdmin(String username, String email, String fullName, String password) {
        if (userRepository.existsByRole(Role.SUPER_ADMIN)) {
            return userRepository.findAll().stream()
                    .filter(user -> user.getRole() == Role.SUPER_ADMIN)
                    .findFirst()
                    .orElseThrow();
        }
        return createUser(username, email, fullName, password, Role.SUPER_ADMIN);
    }

    @Transactional(readOnly = true)
    public User getByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Transactional(readOnly = true)
    public User getById(UUID userId) {
        return userRepository.findById(userId).orElse(null);
    }

    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @Transactional(readOnly = true)
    public List<User> listUsers() {
        return userRepository.findAll();
    }

    private User createUser(String username, String email, String fullName, String password, Role role) {
        if (userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException("username", username);
        }
        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException("email", email);
        }
        User user = User.create(username, email, fullName, passwordEncoder.encode(password), role);
        return userRepository.save(user);
    }
}


