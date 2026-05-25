package com.gestaoterras.application.user;

import com.gestaoterras.domain.exception.AuthenticationFailedException;
import com.gestaoterras.domain.exception.RefreshTokenException;
import com.gestaoterras.domain.user.RefreshToken;
import com.gestaoterras.domain.user.RefreshTokenRepository;
import com.gestaoterras.domain.user.Role;
import com.gestaoterras.domain.user.User;
import com.gestaoterras.domain.user.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@Transactional
public class AuthService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(UserService userService,
                       UserRepository userRepository,
                       RefreshTokenRepository refreshTokenRepository,
                       PasswordEncoder passwordEncoder,
                       TokenService tokenService) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public User registerPublic(RegisterUserCommand command) {
        RegisterUserCommand tecnicoCommand = new RegisterUserCommand(
                command.username(),
                command.email(),
                command.fullName(),
                command.password(),
                Role.TECNICO
        );
        return userService.registerPublicTecnico(tecnicoCommand);
    }

    public User registerPrivileged(RegisterUserCommand command) {
        return userService.registerPrivilegedUser(command);
    }

    public AuthTokens login(LoginCommand command) {
        User user = userRepository.findByUsername(command.username())
                .filter(User::isActive)
                .orElseThrow(() -> new AuthenticationFailedException("Invalid credentials"));

        if (!passwordEncoder.matches(command.password(), user.getPasswordHash())) {
            throw new AuthenticationFailedException("Invalid credentials");
        }

        refreshTokenRepository.revokeAllByUserId(user.getId());
        return issueTokens(user);
    }

    public AuthTokens refresh(String refreshToken) {
        TokenService.ParsedToken parsedToken = tokenService.parseRefreshToken(refreshToken);
        RefreshToken persistedToken = refreshTokenRepository.findByTokenId(parsedToken.tokenId())
                .orElseThrow(() -> new RefreshTokenException("Refresh token not found"));

        if (!persistedToken.isActiveAt(Instant.now())) {
            throw new RefreshTokenException("Refresh token is not active");
        }

        User user = userRepository.findById(parsedToken.userId())
                .filter(User::isActive)
                .orElseThrow(() -> new RefreshTokenException("User not found for refresh token"));

        persistedToken.revoke();
        refreshTokenRepository.save(persistedToken);
        return issueTokens(user);
    }

    private AuthTokens issueTokens(User user) {
        TokenService.TokenPayload accessToken = tokenService.generateAccessToken(user);
        String refreshTokenId = UUID.randomUUID().toString();
        TokenService.TokenPayload refreshToken = tokenService.generateRefreshToken(user, refreshTokenId);
        refreshTokenRepository.save(RefreshToken.issue(user.getId(), refreshTokenId, refreshToken.expiresAt()));
        return new AuthTokens(accessToken.token(), refreshToken.token(), accessToken.expiresAt(), refreshToken.expiresAt());
    }
}

