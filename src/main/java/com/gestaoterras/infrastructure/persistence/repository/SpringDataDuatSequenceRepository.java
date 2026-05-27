package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.infrastructure.persistence.entity.DuatSequence;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface SpringDataDuatSequenceRepository extends JpaRepository<DuatSequence, String> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select sequence from DuatSequence sequence where sequence.name = :name")
    Optional<DuatSequence> findByNameForUpdate(String name);
}

