package com.gestaoterras.application.document;

import com.gestaoterras.application.common.Actor;
import com.gestaoterras.domain.audit.AuditAction;
import com.gestaoterras.domain.audit.AuditEntry;
import com.gestaoterras.domain.audit.AuditEntryRepository;
import com.gestaoterras.domain.document.DocumentMetadata;
import com.gestaoterras.domain.document.DocumentRepository;
import com.gestaoterras.domain.document.DocumentType;
import com.gestaoterras.domain.document.StoragePort;
import com.gestaoterras.domain.document.StoredFile;
import com.gestaoterras.domain.duat.Duat;
import com.gestaoterras.domain.duat.DuatRepository;
import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.domain.exception.DocumentNotFoundException;
import com.gestaoterras.domain.exception.DuatNotFoundException;
import com.gestaoterras.domain.exception.ForbiddenOperationException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final DuatRepository duatRepository;
    private final StoragePort storagePort;
    private final AuditEntryRepository auditEntryRepository;

    @PreAuthorize("isAuthenticated()")
    public DocumentMetadata upload(UUID duatId, DocumentType documentType, MultipartFile file, Actor actor) {
        Duat duat = loadDuat(duatId);
        String folder = duatId.toString();
        StoredFile storedFile = storagePort.store(folder, file);
        DocumentMetadata documentMetadata = DocumentMetadata.create(
                duatId,
                actor.id(),
                documentType,
                file.getOriginalFilename(),
                storedFile.storedFilename(),
                file.getContentType() == null ? "application/octet-stream" : file.getContentType(),
                file.getSize(),
                storedFile.storagePath()
        );
        DocumentMetadata saved = documentRepository.save(documentMetadata);
        auditEntryRepository.save(AuditEntry.create(duat.getId(), actor.id(), AuditAction.DOCUMENT_UPLOAD, duat.getStatus(), duat.getStatus(), saved.getOriginalFilename()));
        log.info("Document {} uploaded for DUAT {} by actor {}", saved.getId(), duatId, actor.id());
        return saved;
    }

    @PreAuthorize("isAuthenticated()")
    @Transactional(readOnly = true)
    public List<DocumentMetadata> listByDuat(UUID duatId) {
        loadDuat(duatId);
        return documentRepository.findByDuatId(duatId);
    }

    @Transactional(readOnly = true)
    public DownloadedDocument download(UUID documentId, Actor actor) {
        DocumentMetadata documentMetadata = documentRepository.findById(documentId)
                .orElseThrow(() -> new DocumentNotFoundException(documentId));
        Duat duat = loadDuat(documentMetadata.getDuatId());
        boolean canDownload = actor != null || duat.getStatus() == DuatStatus.APROVADO || duat.getStatus() == DuatStatus.FINALIZADO;
        if (!canDownload) {
            log.warn("Unauthorized document download attempt for document {} and DUAT {}", documentId, duat.getId());
            throw new ForbiddenOperationException("Authentication is required to download documents for non-public DUAT records");
        }
        byte[] bytes = storagePort.read(documentMetadata.getStoragePath());
        log.debug("Document {} downloaded", documentId);
        return new DownloadedDocument(documentMetadata.getOriginalFilename(), documentMetadata.getContentType(), bytes);
    }

    private Duat loadDuat(UUID duatId) {
        return duatRepository.findById(duatId).orElseThrow(() -> new DuatNotFoundException(duatId));
    }
}
