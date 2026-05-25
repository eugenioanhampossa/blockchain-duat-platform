package com.gestaoterras.web.document;

import com.gestaoterras.domain.document.DocumentMetadata;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DocumentWebMapper {

    DocumentResponse toResponse(DocumentMetadata documentMetadata);
}

