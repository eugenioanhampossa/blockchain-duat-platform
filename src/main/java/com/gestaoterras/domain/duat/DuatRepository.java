package com.gestaoterras.domain.duat;

import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DuatRepository {

    Duat save(Duat duat);

    Optional<Duat> findById(UUID id);

    Page<Duat> search(DuatSearchCriteria criteria);

    List<Duat> findByStatus(DuatStatus status);

    boolean existsByDuatNumber(String duatNumber);

    boolean existsByDuatNumberAndIdNot(String duatNumber, UUID excludedId);
}

