package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.infrastructure.persistence.entity.DocumentMetadataJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataDocumentRepository extends JpaRepository<DocumentMetadataJpaEntity, UUID> {

    List<DocumentMetadataJpaEntity> findByDuatId(UUID duatId);
}

