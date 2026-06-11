package com.gestaoterras.web.duat;

import com.gestaoterras.domain.duat.DuatStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Schema(name = "DuatResponse", description = "DUAT process details")
public record DuatResponse(

        @Schema(description = "DUAT process identifier", example = "7db486aa-1b4f-49b6-a009-cbe2c0e8f834")
        UUID id,

        @Schema(description = "Sequential DUAT number", example = "1001")
        long duatNumber,

        @Schema(description = "Full name of the DUAT holder", example = "Maria Silva")
        String ownerName,

        @Schema(description = "Mozambican NUIT with exactly 9 digits", example = "123456789")
        String nuit,

        @Schema(description = "Mozambican identity card with 12 digits followed by 1 letter", example = "123456789012A")
        String identityCard,

        @Schema(description = "Province where the land parcel is located", example = "Maputo")
        String province,

        @Schema(description = "District where the land parcel is located", example = "Boane")
        String district,

        @Schema(description = "Neighborhood where the land parcel is located", example = "Matola Rio")
        String neighborhood,

        @Schema(description = "Block or quarter reference inside the neighborhood", example = "Q1")
        String block,

        @Schema(description = "Land plot number", example = "T-100")
        String landPlotNumber,

        @Schema(description = "Area of the parcel in square meters", example = "1500.50")
        BigDecimal area,

        @Schema(description = "GPS coordinates in free text or lat,lng format", example = "-25.9200,32.5000")
        String coordinates,

        @Schema(description = "Current DUAT process status", example = "SUBMETIDO")
        DuatStatus status,

        @Schema(description = "Identifier of the user who submitted the DUAT", example = "9880f0d0-7bbb-40aa-a8df-c203a1d48d6a")
        UUID submittedBy,

        @Schema(description = "Creation timestamp in UTC", example = "2026-05-27T08:15:30Z")
        Instant createdAt,

        @Schema(description = "Last update timestamp in UTC", example = "2026-05-27T09:00:00Z")
        Instant updatedAt) {
}
