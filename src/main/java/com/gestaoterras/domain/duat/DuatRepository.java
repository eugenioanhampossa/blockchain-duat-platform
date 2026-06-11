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

    boolean existsByDuatNumber(long duatNumber);

    boolean existsByDuatNumberAndIdNot(long duatNumber, UUID excludedId);

    boolean existsByNuit(String nuit);

    boolean existsByNuitAndIdNot(String nuit, UUID excludedId);
}

