package com.gestaoterras.web.duat;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "DuatAvailabilityResponse", description = "Availability result for a DUAT unique field check")
public record DuatAvailabilityResponse(
        @Schema(description = "Name of the checked field", example = "nuit")
        String field,
        @Schema(description = "Checked value", example = "123456789")
        String value,
        @Schema(description = "Whether the value is available for use", example = "true")
        boolean available,
        @Schema(description = "Human-readable result for client-side display", example = "NUIT is available")
        String message) {
}
