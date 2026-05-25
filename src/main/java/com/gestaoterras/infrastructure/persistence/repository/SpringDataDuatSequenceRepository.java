package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.infrastructure.persistence.entity.DuatSequenceJpaEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface SpringDataDuatSequenceRepository extends JpaRepository<DuatSequenceJpaEntity, String> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select sequence from DuatSequenceJpaEntity sequence where sequence.name = :name")
    Optional<DuatSequenceJpaEntity> findByNameForUpdate(String name);
}

