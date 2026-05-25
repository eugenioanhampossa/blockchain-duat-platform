package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.infrastructure.persistence.entity.AuditEntryJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataAuditEntryRepository extends JpaRepository<AuditEntryJpaEntity, UUID> {

    List<AuditEntryJpaEntity> findByDuatIdOrderByTimestampDesc(UUID duatId);
}

