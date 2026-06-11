package com.gestaoterras.web.duat;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.gestaoterras.common.validation.MozambicanIdentityCard;
import com.gestaoterras.common.validation.MozambicanNuit;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(name = "DuatRequest", description = "Payload used to submit or update a DUAT process")
public record DuatRequest(
        @JsonAlias("nomeTitular")
        @Schema(description = "Full name of the DUAT holder", example = "Maria Silva", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Owner name is required")
        @Size(max = 255, message = "Owner name cannot exceed 255 characters")
        String ownerName,
        @JsonAlias("numeroNuit")
        @Schema(description = "Mozambican NUIT with exactly 9 digits", example = "123456789", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "NUIT is required")
        @MozambicanNuit(message = "NUIT must contain exactly 9 digits")
        String nuit,
        @JsonAlias("numeroBi")
        @Schema(description = "Mozambican identity card with 12 digits followed by 1 letter", example = "123456789012A", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Identity card is required")
        @MozambicanIdentityCard(message = "Identity card must contain 12 digits followed by 1 letter")
        String identityCard,
        @JsonAlias("provincia")
        @Schema(description = "Province where the land parcel is located", example = "Maputo", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Province is required")
        @Size(max = 120, message = "Province cannot exceed 120 characters")
        String province,
        @JsonAlias("distrito")
        @Schema(description = "District where the land parcel is located", example = "Boane", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "District is required")
        @Size(max = 120, message = "District cannot exceed 120 characters")
        String district,
        @JsonAlias("bairro")
        @Schema(description = "Neighborhood where the land parcel is located", example = "Matola Rio", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Neighborhood is required")
        @Size(max = 120, message = "Neighborhood cannot exceed 120 characters")
        String neighborhood,
        @JsonAlias("quarteirao")
        @Schema(description = "Block or quarter reference inside the neighborhood", example = "Q1")
        @Size(max = 120, message = "Block cannot exceed 120 characters")
        String block,
        @JsonAlias("numeroTerreno")
        @Schema(description = "Land plot number", example = "T-100", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Land plot number is required")
        @Size(max = 120, message = "Land plot number cannot exceed 120 characters")
        String landPlotNumber,
        @Schema(description = "Area of the parcel in square meters", example = "1500.50", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Area is required")
        @DecimalMin(value = "0.01", message = "Area must be greater than 0")
        BigDecimal area,
        @JsonAlias("coordenadas")
        @Schema(description = "GPS coordinates in free text or lat,lng format", example = "-25.9200,32.5000", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Coordinates are required")
        @Size(max = 5000, message = "Coordinates cannot exceed 5000 characters")
        String coordinates) {
}
