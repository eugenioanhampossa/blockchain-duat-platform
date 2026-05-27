package com.gestaoterras.infrastructure.persistence.entity;

import com.gestaoterras.domain.document.DocumentType;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "document_metadata", indexes = {
        @Index(name = "idx_document_duat", columnList = "duat_id"),
        @Index(name = "idx_document_uploaded_by", columnList = "uploaded_by")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_document_metadata_stored_filename", columnNames = "stored_filename")
})
@Access(AccessType.FIELD)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class DocumentMetadata extends AbstractCreatedAudit {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "duat_id", nullable = false, updatable = false,
            foreignKey = @ForeignKey(name = "fk_document_metadata_duat"))
    private Duat duat;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "uploaded_by", nullable = false, updatable = false,
            foreignKey = @ForeignKey(name = "fk_document_metadata_uploaded_by_user"))
    private User uploadedByUser;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", nullable = false, length = 60)
    private DocumentType documentType;

    @NotBlank
    @Size(max = 255)
    @Column(name = "original_filename", nullable = false, length = 255)
    private String originalFilename;

    @NotBlank
    @Size(max = 255)
    @Column(name = "stored_filename", nullable = false, length = 255)
    private String storedFilename;

    @NotBlank
    @Size(max = 150)
    @Column(name = "content_type", nullable = false, length = 150)
    private String contentType;

    @PositiveOrZero
    @Column(nullable = false)
    private long size;

    @NotBlank
    @Size(max = 500)
    @Column(name = "storage_path", nullable = false, length = 500)
    private String storagePath;

}

