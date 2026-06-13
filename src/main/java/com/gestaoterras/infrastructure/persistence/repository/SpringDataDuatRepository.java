package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.infrastructure.persistence.entity.Duat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface SpringDataDuatRepository extends JpaRepository<Duat, UUID>, JpaSpecificationExecutor<Duat> {

    List<Duat> findByStatus(DuatStatus status);

    boolean existsByDuatNumber(String duatNumber);

    boolean existsByDuatNumberAndIdNot(String duatNumber, UUID id);
}

