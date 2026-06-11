package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.infrastructure.persistence.entity.AuditEntry;
import com.gestaoterras.infrastructure.persistence.entity.Duat;
import com.gestaoterras.infrastructure.persistence.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AuditEntryPersistenceMapper {

    @Mapping(target = "duatId", source = "duat.id")
    @Mapping(target = "actorId", source = "actor.id")
    com.gestaoterras.domain.audit.AuditEntry toDomain(AuditEntry entity);

    @Mapping(target = "duat", source = "duatId")
    @Mapping(target = "actor", source = "actorId")
    AuditEntry toEntity(com.gestaoterras.domain.audit.AuditEntry auditEntry);

    default Duat mapDuat(UUID duatId) {
        if (duatId == null) {
            return null;
        }
        return Duat.builder()
                .id(duatId)
                .build();
    }

    default User mapUser(UUID actorId) {
        if (actorId == null) {
            return null;
        }
        return User.builder()
                .id(actorId)
                .build();
    }
}

