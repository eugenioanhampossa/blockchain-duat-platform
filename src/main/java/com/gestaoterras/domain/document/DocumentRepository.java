package com.gestaoterras.domain.document;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DocumentRepository {

    DocumentMetadata save(DocumentMetadata documentMetadata);

    Optional<DocumentMetadata> findById(UUID id);

    List<DocumentMetadata> findByDuatId(UUID duatId);
}

