package com.gestaoterras.web.duat;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(name = "DuatRequest", description = "Payload used to submit or update a DUAT process")
public record DuatRequest(
        @JsonAlias("nomeTitular")
        @Schema(description = "Full name of the DUAT holder", example = "Maria Silva")
        @NotBlank
        @Size(max = 255)
        String ownerName,
        @JsonAlias("provincia")
        @Schema(description = "Province where the land parcel is located", example = "Maputo")
        @NotBlank
        @Size(max = 120)
        String province,
        @JsonAlias("distrito")
        @Schema(description = "District where the land parcel is located", example = "Boane")
        @NotBlank
        @Size(max = 120)
        String district,
        @JsonAlias("bairro")
        @Schema(description = "Neighborhood where the land parcel is located", example = "Matola Rio")
        @NotBlank
        @Size(max = 120)
        String neighborhood,
        @JsonAlias("quarteirao")
        @Schema(description = "Block or quarter reference inside the neighborhood", example = "Q1")
        @Size(max = 120)
        String block,
        @JsonAlias("numeroTerreno")
        @Schema(description = "Land plot number", example = "T-100")
        @NotBlank
        @Size(max = 120)
        String landPlotNumber,
        @Schema(description = "Area of the parcel in square meters", example = "1500.50")
        @NotNull
        @DecimalMin("0.01")
        BigDecimal area,
        @JsonAlias("coordenadas")
        @Schema(description = "GPS coordinates in free text or lat,lng format", example = "-25.9200,32.5000")
        @NotBlank
        @Size(max = 5000)
        String coordinates) {
}
