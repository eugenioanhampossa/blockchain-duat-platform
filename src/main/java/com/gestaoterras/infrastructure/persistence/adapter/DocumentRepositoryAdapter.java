package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.document.DocumentMetadata;
import com.gestaoterras.domain.document.DocumentRepository;
import com.gestaoterras.infrastructure.persistence.mapper.DocumentPersistenceMapper;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataDocumentRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DocumentRepositoryAdapter implements DocumentRepository {

    private final SpringDataDocumentRepository repository;
    private final DocumentPersistenceMapper mapper;

    public DocumentRepositoryAdapter(SpringDataDocumentRepository repository, DocumentPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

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
        return repository.findByDuatId(duatId).stream().map(mapper::toDomain).toList();
    }
}

