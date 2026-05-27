package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.infrastructure.persistence.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserPersistenceMapper {

    com.gestaoterras.domain.user.User toDomain(User entity);

    User toEntity(com.gestaoterras.domain.user.User user);
}

