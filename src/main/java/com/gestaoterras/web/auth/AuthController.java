package com.gestaoterras.web.auth;

import com.gestaoterras.application.user.AuthService;
import com.gestaoterras.application.user.AuthTokens;
import com.gestaoterras.application.user.LoginCommand;
import com.gestaoterras.application.user.RegisterUserCommand;
import com.gestaoterras.application.user.TokenService;
import com.gestaoterras.application.user.UserService;
import com.gestaoterras.domain.user.User;
import com.gestaoterras.infrastructure.security.AuthenticatedUserPrincipal;
import com.gestaoterras.web.common.ApiEnvelope;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/auth", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Authentication", description = "User registration, authentication, token refresh, and profile endpoints")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    private final TokenService tokenService;
    private final UserWebMapper mapper;

    @Operation(summary = "Register a public user", description = "Creates a new public account. When no role is provided, the user is registered as TECNICO.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "User registered successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid registration data", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "User already exists", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiEnvelope<UserResponse> registerPublic(@Valid @RequestBody RegisterRequest request) {
        log.info("Handling public registration request username={} role={}", request.username(), request.role());
        User user = authService.registerPublic(toCommand(request));
        return new ApiEnvelope<>(mapper.toResponse(user));
    }

    @Operation(summary = "Create a privileged user", description = "Creates a SUPERVISOR or SUPER_ADMIN account.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Privileged user created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid registration data", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only SUPER_ADMIN can create privileged users", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "User already exists", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping("/users")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiEnvelope<UserResponse> registerPrivileged(@Valid @RequestBody RegisterRequest request) {
        log.info("Handling privileged registration request username={} role={}", request.username(), request.role());
        User user = authService.registerPrivileged(toCommand(request));
        return new ApiEnvelope<>(mapper.toResponse(user));
    }

    @Operation(summary = "Authenticate user", description = "Authenticates a user and returns access and refresh JWT tokens.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Authentication successful"),
            @ApiResponse(responseCode = "400", description = "Invalid login payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Invalid credentials", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping("/login")
    public ApiEnvelope<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        log.info("Handling login request username={}", request.username());
        AuthTokens tokens = authService.login(new LoginCommand(request.username(), request.password()));
        User user = loadUserFromAccessToken(tokens.accessToken());
        return new ApiEnvelope<>(mapper.toAuthResponse(tokens, mapper.toResponse(user)));
    }

    @Operation(summary = "Refresh access token", description = "Exchanges a valid refresh token for a new access token pair.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Token refreshed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid refresh request", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Invalid or expired refresh token", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping("/refresh")
    public ApiEnvelope<AuthResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        log.info("Handling token refresh request");
        AuthTokens tokens = authService.refresh(request.refreshToken());
        User user = loadUserFromAccessToken(tokens.accessToken());
        return new ApiEnvelope<>(mapper.toAuthResponse(tokens, mapper.toResponse(user)));
    }

    @Operation(summary = "Get current user", description = "Returns the authenticated user profile.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Current user loaded successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/me")
    public ApiEnvelope<UserResponse> me(@Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.debug("Handling current-user request actorId={}", principal.getId());
        User user = userService.getById(principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(user));
    }

    @Operation(summary = "List all users", description = "Returns all registered platform users.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Users loaded successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only SUPER_ADMIN can list users", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/users")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ApiEnvelope<List<UserResponse>> listUsers() {
        log.debug("Handling list-users request");
        return new ApiEnvelope<>(userService.listUsers().stream().map(mapper::toResponse).toList());
    }

    private RegisterUserCommand toCommand(RegisterRequest request) {
        return new RegisterUserCommand(request.username(), request.email(), request.fullName(), request.password(), request.role());
    }

    private User loadUserFromAccessToken(String accessToken) {
        TokenService.ParsedToken parsedToken = tokenService.parseAccessToken(accessToken);
        return userService.getById(parsedToken.userId());
    }
}
