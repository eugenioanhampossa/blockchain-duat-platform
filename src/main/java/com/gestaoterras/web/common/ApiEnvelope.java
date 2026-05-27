package com.gestaoterras.web.common;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "ApiResponse", description = "Standard successful API response envelope")
public record ApiEnvelope<T>(
        @Schema(description = "Timestamp when the response was generated", example = "2026-05-27T10:15:30Z")
        Instant timestamp,
        @Schema(description = "Response payload")
        T data) {

    public ApiEnvelope(T data) {
        this(Instant.now(), data);
    }
}

