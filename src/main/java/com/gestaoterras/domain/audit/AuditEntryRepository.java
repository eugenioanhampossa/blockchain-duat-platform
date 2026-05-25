package com.gestaoterras.domain.audit;

import java.util.List;
import java.util.UUID;

public interface AuditEntryRepository {

    AuditEntry save(AuditEntry auditEntry);

    List<AuditEntry> findByDuatId(UUID duatId);

    List<AuditEntry> findAll();
}

