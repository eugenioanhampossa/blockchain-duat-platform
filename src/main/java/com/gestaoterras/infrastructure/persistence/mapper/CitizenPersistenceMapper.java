package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.infrastructure.persistence.entity.Citizen;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CitizenPersistenceMapper {

    com.gestaoterras.domain.citizen.Citizen toDomain(Citizen entity);

    Citizen toEntity(com.gestaoterras.domain.citizen.Citizen citizen);
}
