package com.gestaoterras.web.citizen;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(name = "CitizenResponse", description = "Citizen details exposed by the API")
public record CitizenResponse(
        @Schema(description = "Citizen identifier")
        UUID id,
        @Schema(description = "Citizen full name", example = "Maria Silva")
        String fullName,
        @Schema(description = "Mozambican NUIT with exactly 9 digits", example = "123456789")
        String nuit,
        @Schema(description = "Mozambican identity card with 12 digits followed by 1 letter", example = "123456789012A")
        String identityCard,
        @Schema(description = "Creation timestamp in UTC", example = "2026-05-27T08:15:30Z")
        Instant createdAt,
        @Schema(description = "Last update timestamp in UTC", example = "2026-05-27T09:00:00Z")
        Instant updatedAt) {
}
