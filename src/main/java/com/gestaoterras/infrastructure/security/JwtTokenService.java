package com.gestaoterras.infrastructure.security;

import com.gestaoterras.application.user.TokenService;
import com.gestaoterras.domain.exception.AuthenticationFailedException;
import com.gestaoterras.domain.exception.RefreshTokenException;
import com.gestaoterras.domain.user.User;
import com.gestaoterras.infrastructure.configuration.ApplicationProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtTokenService implements TokenService {

    private final ApplicationProperties applicationProperties;

    public JwtTokenService(ApplicationProperties applicationProperties) {
        this.applicationProperties = applicationProperties;
    }

    @Override
    public TokenPayload generateAccessToken(User user) {
        Instant expiresAt = Instant.now().plus(applicationProperties.security().jwt().accessExpiration());
        String token = Jwts.builder()
                .issuer(applicationProperties.security().jwt().issuer())
                .subject(user.getUsername())
                .claim("uid", user.getId().toString())
                .claim("role", user.getRole().name())
                .claim("type", "access")
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(expiresAt))
                .signWith(accessKey())
                .compact();
        return new TokenPayload(token, expiresAt);
    }

    @Override
    public TokenPayload generateRefreshToken(User user, String tokenId) {
        Instant expiresAt = Instant.now().plus(applicationProperties.security().jwt().refreshExpiration());
        String token = Jwts.builder()
                .issuer(applicationProperties.security().jwt().issuer())
                .subject(user.getUsername())
                .claim("uid", user.getId().toString())
                .claim("role", user.getRole().name())
                .claim("type", "refresh")
                .id(tokenId)
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(expiresAt))
                .signWith(refreshKey())
                .compact();
        return new TokenPayload(token, expiresAt);
    }

    @Override
    public ParsedToken parseAccessToken(String token) {
        try {
            Claims claims = Jwts.parser().verifyWith(accessKey()).build().parseSignedClaims(token).getPayload();
            validateType(claims, "access");
            return toParsedToken(claims);
        } catch (JwtException | IllegalArgumentException ex) {
            throw new AuthenticationFailedException("Invalid access token");
        }
    }

    @Override
    public ParsedToken parseRefreshToken(String token) {
        try {
            Claims claims = Jwts.parser().verifyWith(refreshKey()).build().parseSignedClaims(token).getPayload();
            validateType(claims, "refresh");
            return toParsedToken(claims);
        } catch (JwtException | IllegalArgumentException ex) {
            throw new RefreshTokenException("Invalid refresh token");
        }
    }

    private ParsedToken toParsedToken(Claims claims) {
        return new ParsedToken(
                UUID.fromString(claims.get("uid", String.class)),
                claims.getSubject(),
                claims.get("role", String.class),
                claims.getId(),
                claims.getExpiration().toInstant()
        );
    }

    private void validateType(Claims claims, String expectedType) {
        String actualType = claims.get("type", String.class);
        if (!expectedType.equals(actualType)) {
            throw new JwtException("Unexpected token type");
        }
    }

    private SecretKey accessKey() {
        return Keys.hmacShaKeyFor(applicationProperties.security().jwt().accessSecret().getBytes(StandardCharsets.UTF_8));
    }

    private SecretKey refreshKey() {
        return Keys.hmacShaKeyFor(applicationProperties.security().jwt().refreshSecret().getBytes(StandardCharsets.UTF_8));
    }
}

