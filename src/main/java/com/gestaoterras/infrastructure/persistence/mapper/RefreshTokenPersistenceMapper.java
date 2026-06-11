package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.infrastructure.persistence.entity.RefreshToken;
import com.gestaoterras.infrastructure.persistence.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.UUID;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RefreshTokenPersistenceMapper {

    @Mapping(target = "userId", source = "user.id")
    com.gestaoterras.domain.user.RefreshToken toDomain(RefreshToken entity);

    @Mapping(target = "user", source = "userId")
    RefreshToken toEntity(com.gestaoterras.domain.user.RefreshToken refreshToken);

    default User map(UUID userId) {
        if (userId == null) {
            return null;
        }
        return User.builder()
                .id(userId)
                .build();
    }
}

