package com.gestaoterras.web.citizen;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(name = "CitizenSummaryResponse", description = "Citizen summary embedded in related resources")
public record CitizenSummaryResponse(
        @Schema(description = "Citizen identifier")
        UUID id,
        @Schema(description = "Citizen full name", example = "Maria Silva")
        String fullName,
        @Schema(description = "Mozambican NUIT with exactly 9 digits", example = "123456789")
        String nuit,
        @Schema(description = "Mozambican identity card with 12 digits followed by 1 letter", example = "123456789012A")
        String identityCard) {
}
