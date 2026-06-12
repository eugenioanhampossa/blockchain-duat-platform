package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.citizen.Citizen;
import com.gestaoterras.domain.citizen.CitizenRepository;
import com.gestaoterras.domain.citizen.CitizenSearchCriteria;
import com.gestaoterras.infrastructure.persistence.mapper.CitizenPersistenceMapper;
import com.gestaoterras.infrastructure.persistence.repository.CitizenSpecifications;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataCitizenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CitizenRepositoryAdapter implements CitizenRepository {

    private final SpringDataCitizenRepository repository;
    private final CitizenPersistenceMapper mapper;

    @Override
    public Citizen save(Citizen citizen) {
        return mapper.toDomain(repository.save(mapper.toEntity(citizen)));
    }

    @Override
    public Optional<Citizen> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Citizen> search(CitizenSearchCriteria criteria) {
        return repository.findAll(CitizenSpecifications.from(criteria), criteria.pageable()).map(mapper::toDomain);
    }

    @Override
    public boolean existsByNuit(String nuit) {
        return repository.existsByNuit(nuit);
    }

    @Override
    public boolean existsByNuitAndIdNot(String nuit, UUID excludedId) {
        return repository.existsByNuitAndIdNot(nuit, excludedId);
    }

    @Override
    public boolean existsByIdentityCard(String identityCard) {
        return repository.existsByIdentityCard(identityCard);
    }

    @Override
    public boolean existsByIdentityCardAndIdNot(String identityCard, UUID excludedId) {
        return repository.existsByIdentityCardAndIdNot(identityCard, excludedId);
    }
}
