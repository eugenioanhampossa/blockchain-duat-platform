package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.document.DocumentMetadata;
import com.gestaoterras.domain.document.DocumentRepository;
import com.gestaoterras.infrastructure.persistence.mapper.DocumentPersistenceMapper;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataDocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class DocumentRepositoryAdapter implements DocumentRepository {

    private final SpringDataDocumentRepository repository;
    private final DocumentPersistenceMapper mapper;


    @Override
    public DocumentMetadata save(DocumentMetadata documentMetadata) {
        return mapper.toDomain(repository.save(mapper.toEntity(documentMetadata)));
    }

    @Override
    public Optional<DocumentMetadata> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<DocumentMetadata> findByDuatId(UUID duatId) {
        return repository.findByDuat_Id(duatId).stream().map(mapper::toDomain).toList();
    }
}

