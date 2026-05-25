package com.gestaoterras.domain.document;

import java.time.Instant;
import java.util.UUID;

public class DocumentMetadata {

    private UUID id;
    private UUID duatId;
    private UUID uploadedBy;
    private DocumentType documentType;
    private String originalFilename;
    private String storedFilename;
    private String contentType;
    private long size;
    private String storagePath;
    private Instant createdAt;

    public DocumentMetadata(UUID id,
                            UUID duatId,
                            UUID uploadedBy,
                            DocumentType documentType,
                            String originalFilename,
                            String storedFilename,
                            String contentType,
                            long size,
                            String storagePath,
                            Instant createdAt) {
        this.id = id;
        this.duatId = duatId;
        this.uploadedBy = uploadedBy;
        this.documentType = documentType;
        this.originalFilename = originalFilename;
        this.storedFilename = storedFilename;
        this.contentType = contentType;
        this.size = size;
        this.storagePath = storagePath;
        this.createdAt = createdAt;
    }

    public static DocumentMetadata create(UUID duatId,
                                          UUID uploadedBy,
                                          DocumentType documentType,
                                          String originalFilename,
                                          String storedFilename,
                                          String contentType,
                                          long size,
                                          String storagePath) {
        return new DocumentMetadata(
                UUID.randomUUID(),
                duatId,
                uploadedBy,
                documentType,
                originalFilename,
                storedFilename,
                contentType,
                size,
                storagePath,
                Instant.now()
        );
    }

    public UUID getId() {
        return id;
    }

    public UUID getDuatId() {
        return duatId;
    }

    public UUID getUploadedBy() {
        return uploadedBy;
    }

    public DocumentType getDocumentType() {
        return documentType;
    }

    public String getOriginalFilename() {
        return originalFilename;
    }

    public String getStoredFilename() {
        return storedFilename;
    }

    public String getContentType() {
        return contentType;
    }

    public long getSize() {
        return size;
    }

    public String getStoragePath() {
        return storagePath;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

