package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.domain.audit.AuditEntry;
import com.gestaoterras.infrastructure.persistence.entity.AuditEntryJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuditEntryPersistenceMapper {

    AuditEntry toDomain(AuditEntryJpaEntity entity);

    AuditEntryJpaEntity toEntity(AuditEntry auditEntry);
}

