package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.infrastructure.persistence.entity.DocumentMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataDocumentRepository extends JpaRepository<DocumentMetadata, UUID> {

    List<DocumentMetadata> findByDuat_Id(UUID duatId);
}

