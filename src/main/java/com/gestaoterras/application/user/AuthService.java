package com.gestaoterras.application.user;

import com.gestaoterras.domain.exception.AuthenticationFailedException;
import com.gestaoterras.domain.exception.RefreshTokenException;
import com.gestaoterras.domain.user.RefreshToken;
import com.gestaoterras.domain.user.RefreshTokenRepository;
import com.gestaoterras.domain.user.Role;
import com.gestaoterras.domain.user.User;
import com.gestaoterras.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public User registerPublic(RegisterUserCommand command) {
        RegisterUserCommand tecnicoCommand = new RegisterUserCommand(
                command.username(),
                command.email(),
                command.fullName(),
                command.password(),
                Role.TECNICO
        );
        User user = userService.registerPublicTecnico(tecnicoCommand);
        log.info("Public user {} registered with role {}", user.getUsername(), user.getRole());
        return user;
    }

    public User registerPrivileged(RegisterUserCommand command) {
        User user = userService.registerPrivilegedUser(command);
        log.info("Privileged user {} registered with role {}", user.getUsername(), user.getRole());
        return user;
    }

    public AuthTokens login(LoginCommand command) {
        User user = userRepository.findByUsername(command.username())
                .filter(User::isActive)
                .orElseThrow(() -> new AuthenticationFailedException("Invalid credentials"));

        if (!passwordEncoder.matches(command.password(), user.getPasswordHash())) {
            log.warn("Authentication failed for username {}", command.username());
            throw new AuthenticationFailedException("Invalid credentials");
        }

        refreshTokenRepository.revokeAllByUserId(user.getId());
        AuthTokens tokens = issueTokens(user);
        log.info("User {} authenticated successfully", user.getUsername());
        return tokens;
    }

    public AuthTokens refresh(String refreshToken) {
        TokenService.ParsedToken parsedToken = tokenService.parseRefreshToken(refreshToken);
        RefreshToken persistedToken = refreshTokenRepository.findByTokenId(parsedToken.tokenId())
                .orElseThrow(() -> new RefreshTokenException("Refresh token not found"));

        if (!persistedToken.isActiveAt(Instant.now())) {
            log.warn("Inactive refresh token used for user {}", parsedToken.userId());
            throw new RefreshTokenException("Refresh token is not active");
        }

        User user = userRepository.findById(parsedToken.userId())
                .filter(User::isActive)
                .orElseThrow(() -> new RefreshTokenException("User not found for refresh token"));

        persistedToken.revoke();
        refreshTokenRepository.save(persistedToken);
        AuthTokens tokens = issueTokens(user);
        log.info("Access token refreshed for user {}", user.getUsername());
        return tokens;
    }

    private AuthTokens issueTokens(User user) {
        TokenService.TokenPayload accessToken = tokenService.generateAccessToken(user);
        String refreshTokenId = UUID.randomUUID().toString();
        TokenService.TokenPayload refreshToken = tokenService.generateRefreshToken(user, refreshTokenId);
        refreshTokenRepository.save(RefreshToken.issue(user.getId(), refreshTokenId, refreshToken.expiresAt()));
        return new AuthTokens(accessToken.token(), refreshToken.token(), accessToken.expiresAt(), refreshToken.expiresAt());
    }
}
