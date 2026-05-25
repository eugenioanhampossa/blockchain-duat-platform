package com.gestaoterras.infrastructure.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "app")
public record ApplicationProperties(Security security, Storage storage, Bootstrap bootstrap) {

    public record Security(Jwt jwt) {
    }

    public record Jwt(String issuer,
                      String accessSecret,
                      String refreshSecret,
                      Duration accessExpiration,
                      Duration refreshExpiration) {
    }

    public record Storage(String basePath) {
    }

    public record Bootstrap(SuperAdmin superAdmin) {
    }

    public record SuperAdmin(String username, String password, String email, String fullName) {
    }
}

