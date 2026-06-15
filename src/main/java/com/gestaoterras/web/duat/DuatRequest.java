package com.gestaoterras.web.duat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

@Schema(name = "DuatRequest", description = "Payload used to submit or update a DUAT process")
public record DuatRequest(
        @Schema(description = "Citizen identifier linked to this DUAT", example = "7db486aa-1b4f-49b6-a009-cbe2c0e8f834", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Citizen id is required")
        UUID citizenId,
        @Schema(description = "Official DUAT number assigned to the process", example = "DUAT-2026-001", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "DUAT number is required")
        @Size(max = 120, message = "DUAT number cannot exceed 120 characters")
        String duatNumber,
        @Schema(description = "Province where the land parcel is located", example = "Maputo", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Province is required")
        @Size(max = 120, message = "Province cannot exceed 120 characters")
        String province,
        @Schema(description = "District where the land parcel is located", example = "Boane", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "District is required")
        @Size(max = 120, message = "District cannot exceed 120 characters")
        String district,
        @Schema(description = "Neighborhood where the land parcel is located", example = "Matola Rio", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Neighborhood is required")
        @Size(max = 120, message = "Neighborhood cannot exceed 120 characters")
        String neighborhood,
        @Schema(description = "Block or quarter reference inside the neighborhood", example = "Q1")
        @Size(max = 120, message = "Block cannot exceed 120 characters")
        String block,
        @Schema(description = "Land plot number", example = "T-100", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Land plot number is required")
        @Size(max = 120, message = "Land plot number cannot exceed 120 characters")
        String landPlotNumber,
        @Schema(description = "Area of the parcel in square meters", example = "1500.50", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Area is required")
        @DecimalMin(value = "0.01", message = "Area must be greater than 0")
        BigDecimal area,
        @Schema(description = "GPS coordinates in free text or lat,lng format", example = "-25.9200,32.5000", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Coordinates are required")
        @Size(max = 5000, message = "Coordinates cannot exceed 5000 characters")
        String coordinates) {
}
