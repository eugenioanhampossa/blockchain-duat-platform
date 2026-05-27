package com.gestaoterras.web.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "ErrorResponse", description = "Standard API error response envelope")
public record ErrorResponse(
        @Schema(description = "Timestamp when the error was generated", example = "2026-05-27T10:15:30Z")
        Instant timestamp,
        @Schema(description = "HTTP status code", example = "400")
        int status,
        @Schema(description = "HTTP status reason", example = "Bad Request")
        String error,
        @Schema(description = "Human-readable error message", example = "Validation failed")
        String message,
        @Schema(description = "Request path that produced the error", example = "/api/duats")
        String path,
        @Schema(description = "Field-level validation errors when applicable")
        Map<String, String> fieldErrors) {

    public ErrorResponse(int status, String error, String message, String path) {
        this(Instant.now(), status, error, message, path, null);
    }

    public ErrorResponse(int status, String error, String message, String path, Map<String, String> fieldErrors) {
        this(Instant.now(), status, error, message, path, fieldErrors);
    }
}
