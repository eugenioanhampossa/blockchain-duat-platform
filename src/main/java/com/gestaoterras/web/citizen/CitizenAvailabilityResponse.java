package com.gestaoterras.web.citizen;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "CitizenAvailabilityResponse", description = "Availability result for a citizen unique field check")
public record CitizenAvailabilityResponse(
        @Schema(description = "Name of the checked field", example = "nuit")
        String field,
        @Schema(description = "Checked value", example = "123456789")
        String value,
        @Schema(description = "Whether the value is available for use", example = "true")
        boolean available,
        @Schema(description = "Human-readable result for client-side display", example = "NUIT is available")
        String message) {
}
