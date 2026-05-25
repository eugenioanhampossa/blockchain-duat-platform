package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.infrastructure.persistence.entity.DuatJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface SpringDataDuatRepository extends JpaRepository<DuatJpaEntity, UUID>, JpaSpecificationExecutor<DuatJpaEntity> {

    List<DuatJpaEntity> findByStatus(DuatStatus status);
}

