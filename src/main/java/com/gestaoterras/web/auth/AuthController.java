package com.gestaoterras.web.auth;

import com.gestaoterras.application.user.AuthService;
import com.gestaoterras.application.user.AuthTokens;
import com.gestaoterras.application.user.LoginCommand;
import com.gestaoterras.application.user.RegisterUserCommand;
import com.gestaoterras.application.user.TokenService;
import com.gestaoterras.application.user.UserService;
import com.gestaoterras.domain.user.User;
import com.gestaoterras.infrastructure.security.AuthenticatedUserPrincipal;
import com.gestaoterras.web.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    private final TokenService tokenService;
    private final UserWebMapper mapper;

    public AuthController(AuthService authService, UserService userService, TokenService tokenService, UserWebMapper mapper) {
        this.authService = authService;
        this.userService = userService;
        this.tokenService = tokenService;
        this.mapper = mapper;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> registerPublic(@Valid @RequestBody RegisterRequest request) {
        User user = authService.registerPublic(toCommand(request));
        return new ApiResponse<>(mapper.toResponse(user));
    }

    @PostMapping("/users")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> registerPrivileged(@Valid @RequestBody RegisterRequest request) {
        User user = authService.registerPrivileged(toCommand(request));
        return new ApiResponse<>(mapper.toResponse(user));
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthTokens tokens = authService.login(new LoginCommand(request.username(), request.password()));
        User user = loadUserFromAccessToken(tokens.accessToken());
        return new ApiResponse<>(mapper.toAuthResponse(tokens, mapper.toResponse(user)));
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        AuthTokens tokens = authService.refresh(request.refreshToken());
        User user = loadUserFromAccessToken(tokens.accessToken());
        return new ApiResponse<>(mapper.toAuthResponse(tokens, mapper.toResponse(user)));
    }

    @GetMapping("/me")
    public ApiResponse<UserResponse> me(@AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        User user = userService.getById(principal.getId());
        return new ApiResponse<>(mapper.toResponse(user));
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ApiResponse<java.util.List<UserResponse>> listUsers() {
        return new ApiResponse<>(userService.listUsers().stream().map(mapper::toResponse).toList());
    }

    private RegisterUserCommand toCommand(RegisterRequest request) {
        return new RegisterUserCommand(request.username(), request.email(), request.fullName(), request.password(), request.role());
    }

    private User loadUserFromAccessToken(String accessToken) {
        TokenService.ParsedToken parsedToken = tokenService.parseAccessToken(accessToken);
        return userService.getById(parsedToken.userId());
    }
}

