package com.gestaoterras.web.citizen;

import com.gestaoterras.common.validation.MozambicanIdentityCard;
import com.gestaoterras.common.validation.MozambicanNuit;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(name = "CitizenRequest", description = "Payload used to create or update a citizen record")
public record CitizenRequest(
        @Schema(description = "Citizen full name", example = "Maria Silva", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Citizen full name is required")
        @Size(max = 255, message = "Citizen full name cannot exceed 255 characters")
        String fullName,
        @Schema(description = "Mozambican NUIT with exactly 9 digits", example = "123456789", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "NUIT is required")
        @MozambicanNuit(message = "NUIT must contain exactly 9 digits")
        String nuit,
        @Schema(description = "Mozambican identity card with 12 digits followed by 1 letter", example = "123456789012A", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Identity card is required")
        @MozambicanIdentityCard(message = "Identity card must contain 12 digits followed by 1 letter")
        String identityCard) {
}
