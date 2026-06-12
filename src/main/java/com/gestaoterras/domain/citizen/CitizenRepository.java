package com.gestaoterras.domain.citizen;

import org.springframework.data.domain.Page;

import java.util.Optional;
import java.util.UUID;

public interface CitizenRepository {

    Citizen save(Citizen citizen);

    Optional<Citizen> findById(UUID id);

    Page<Citizen> search(CitizenSearchCriteria criteria);

    boolean existsByNuit(String nuit);

    boolean existsByNuitAndIdNot(String nuit, UUID excludedId);

    boolean existsByIdentityCard(String identityCard);

    boolean existsByIdentityCardAndIdNot(String identityCard, UUID excludedId);
}
