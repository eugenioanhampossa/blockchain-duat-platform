package com.gestaoterras.web.document;

import com.gestaoterras.domain.document.DocumentType;

import java.time.Instant;
import java.util.UUID;

public record DocumentResponse(UUID id,
                               UUID duatId,
                               UUID uploadedBy,
                               DocumentType documentType,
                               String originalFilename,
                               String contentType,
                               long size,
                               Instant createdAt) {
}

