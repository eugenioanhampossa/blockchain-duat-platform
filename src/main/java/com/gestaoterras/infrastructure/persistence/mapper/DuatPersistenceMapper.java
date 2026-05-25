package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.domain.duat.Duat;
import com.gestaoterras.infrastructure.persistence.entity.DuatJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DuatPersistenceMapper {

    Duat toDomain(DuatJpaEntity entity);

    DuatJpaEntity toEntity(Duat duat);
}

