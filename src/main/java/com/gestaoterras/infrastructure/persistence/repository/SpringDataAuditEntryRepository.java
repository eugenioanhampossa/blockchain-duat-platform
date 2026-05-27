package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.infrastructure.persistence.entity.AuditEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataAuditEntryRepository extends JpaRepository<AuditEntry, UUID> {

    List<AuditEntry> findByDuat_IdOrderByTimestampDesc(UUID duatId);
}

