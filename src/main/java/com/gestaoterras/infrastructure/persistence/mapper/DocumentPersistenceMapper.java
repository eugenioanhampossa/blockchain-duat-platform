package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.infrastructure.persistence.entity.DocumentMetadata;
import com.gestaoterras.infrastructure.persistence.entity.Duat;
import com.gestaoterras.infrastructure.persistence.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DocumentPersistenceMapper {

    @Mapping(target = "duatId", source = "duat.id")
    @Mapping(target = "uploadedBy", source = "uploadedByUser.id")
    com.gestaoterras.domain.document.DocumentMetadata toDomain(DocumentMetadata entity);

    @Mapping(target = "duat", source = "duatId")
    @Mapping(target = "uploadedByUser", source = "uploadedBy")
    DocumentMetadata toEntity(com.gestaoterras.domain.document.DocumentMetadata documentMetadata);

    default Duat mapDuat(UUID duatId) {
        if (duatId == null) {
            return null;
        }
        Duat duat = new Duat();
        duat.setId(duatId);
        return duat;
    }

    default User mapUser(UUID userId) {
        if (userId == null) {
            return null;
        }
        User user = new User();
        user.setId(userId);
        return user;
    }
}

