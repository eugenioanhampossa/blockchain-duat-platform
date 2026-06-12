package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.infrastructure.persistence.entity.Citizen;
import com.gestaoterras.infrastructure.persistence.entity.Duat;
import com.gestaoterras.infrastructure.persistence.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, uses = CitizenPersistenceMapper.class)
public interface DuatPersistenceMapper {

    @Mapping(target = "submittedBy", source = "submittedByUser.id")
    com.gestaoterras.domain.duat.Duat toDomain(Duat entity);

    @Mapping(target = "submittedByUser", source = "submittedBy")
    Duat toEntity(com.gestaoterras.domain.duat.Duat duat);

    default User map(UUID userId) {
        if (userId == null) {
            return null;
        }
        return User.builder()
                .id(userId)
                .build();
    }

    default Citizen mapCitizen(UUID citizenId) {
        if (citizenId == null) {
            return null;
        }
        return Citizen.builder()
                .id(citizenId)
                .build();
    }
}

