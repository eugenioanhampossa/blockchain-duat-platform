package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.infrastructure.persistence.entity.Citizen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface SpringDataCitizenRepository extends JpaRepository<Citizen, UUID>, JpaSpecificationExecutor<Citizen> {

    boolean existsByNuit(String nuit);

    boolean existsByNuitAndIdNot(String nuit, UUID id);

    boolean existsByIdentityCard(String identityCard);

    boolean existsByIdentityCardAndIdNot(String identityCard, UUID id);
}
