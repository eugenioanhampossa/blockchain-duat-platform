package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.audit.AuditEntry;
import com.gestaoterras.domain.audit.AuditEntryRepository;
import com.gestaoterras.infrastructure.persistence.mapper.AuditEntryPersistenceMapper;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataAuditEntryRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class AuditEntryRepositoryAdapter implements AuditEntryRepository {

    private final SpringDataAuditEntryRepository repository;
    private final AuditEntryPersistenceMapper mapper;

    public AuditEntryRepositoryAdapter(SpringDataAuditEntryRepository repository, AuditEntryPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public AuditEntry save(AuditEntry auditEntry) {
        return mapper.toDomain(repository.save(mapper.toEntity(auditEntry)));
    }

    @Override
    public List<AuditEntry> findByDuatId(UUID duatId) {
        return repository.findByDuatIdOrderByTimestampDesc(duatId).stream().map(mapper::toDomain).toList();
    }

    @Override
    public List<AuditEntry> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }
}

