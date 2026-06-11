package com.gestaoterras.web.duat;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(name = "BlockResponse", description = "Blockchain block containing a critical DUAT operation")
public record BlockResponse(

        @Schema(description = "Position of the block in the local chain", example = "12")
        long index,

        @Schema(description = "Recorded operation type", example = "APPROVE")
        String operationType,

        @Schema(description = "Associated DUAT identifier")
        UUID duatId,

        @Schema(description = "Identifier of the actor who triggered the operation")
        UUID actorId,

        @Schema(description = "Timestamp of the block creation in UTC")
        Instant timestamp,

        @Schema(description = "Hash of the previous block")
        String previousHash,

        @Schema(description = "SHA-256 hash of the current block")
        String hash) {
}
