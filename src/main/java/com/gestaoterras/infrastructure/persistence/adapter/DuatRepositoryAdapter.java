package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.duat.Duat;
import com.gestaoterras.domain.duat.DuatRepository;
import com.gestaoterras.domain.duat.DuatSearchCriteria;
import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.infrastructure.persistence.mapper.DuatPersistenceMapper;
import com.gestaoterras.infrastructure.persistence.repository.DuatSpecifications;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataDuatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class DuatRepositoryAdapter implements DuatRepository {

    private final SpringDataDuatRepository repository;
    private final DuatPersistenceMapper mapper;


    @Override
    public Duat save(Duat duat) {
        return mapper.toDomain(repository.save(mapper.toEntity(duat)));
    }

    @Override
    public Optional<Duat> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Duat> search(DuatSearchCriteria criteria) {
        return repository.findAll(DuatSpecifications.from(criteria), criteria.pageable()).map(mapper::toDomain);
    }

    @Override
    public List<Duat> findByStatus(DuatStatus status) {
        return repository.findByStatus(status).stream().map(mapper::toDomain).toList();
    }

    @Override
    public boolean existsByDuatNumber(long duatNumber) {
        return repository.existsByDuatNumber(duatNumber);
    }

    @Override
    public boolean existsByDuatNumberAndIdNot(long duatNumber, UUID excludedId) {
        return repository.existsByDuatNumberAndIdNot(duatNumber, excludedId);
    }

    @Override
    public boolean existsByNuit(String nuit) {
        return repository.existsByNuit(nuit);
    }

    @Override
    public boolean existsByNuitAndIdNot(String nuit, UUID excludedId) {
        return repository.existsByNuitAndIdNot(nuit, excludedId);
    }
}

