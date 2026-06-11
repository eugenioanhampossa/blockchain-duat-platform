package com.gestaoterras.web.duat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

@Schema(name = "DuatStateChangeRequest", description = "Optional review notes attached to a DUAT state transition")
public record DuatStateChangeRequest(

        @Schema(description = "Human-readable notes explaining the state transition", example = "The application was reviewed and is complete")
        @Size(max = 1000)
        String details) {
}
