package com.gestaoterras.web.document;

import com.gestaoterras.domain.document.DocumentType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(name = "DocumentResponse", description = "Stored document metadata linked to a DUAT process")
public record DocumentResponse(
        @Schema(description = "Document identifier")
        UUID id,
        @Schema(description = "Associated DUAT identifier")
        UUID duatId,
        @Schema(description = "Identifier of the user who uploaded the document")
        UUID uploadedBy,
        @Schema(description = "Type of uploaded document", example = "BI")
        DocumentType documentType,
        @Schema(description = "Original file name provided by the client", example = "bi-maria-silva.pdf")
        String originalFilename,
        @Schema(description = "Detected content type", example = "application/pdf")
        String contentType,
        @Schema(description = "File size in bytes", example = "184320")
        long size,
        @Schema(description = "UTC timestamp when the file was stored")
        Instant createdAt) {
}
