package com.gestaoterras.infrastructure.persistence.mapper;

import com.gestaoterras.domain.document.DocumentMetadata;
import com.gestaoterras.infrastructure.persistence.entity.DocumentMetadataJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DocumentPersistenceMapper {

    DocumentMetadata toDomain(DocumentMetadataJpaEntity entity);

    DocumentMetadataJpaEntity toEntity(DocumentMetadata documentMetadata);
}

