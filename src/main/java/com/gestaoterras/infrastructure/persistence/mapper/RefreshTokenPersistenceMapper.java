package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.domain.user.RefreshToken;
import com.gestaoterras.infrastructure.persistence.entity.RefreshTokenJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RefreshTokenPersistenceMapper {

    RefreshToken toDomain(RefreshTokenJpaEntity entity);

    RefreshTokenJpaEntity toEntity(RefreshToken refreshToken);
}

