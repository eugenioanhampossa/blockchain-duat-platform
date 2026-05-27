package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.duat.DuatNumberGenerator;
import com.gestaoterras.infrastructure.persistence.entity.DuatSequence;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataDuatSequenceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Slf4j
@RequiredArgsConstructor
public class DuatNumberGeneratorAdapter implements DuatNumberGenerator {

    private final SpringDataDuatSequenceRepository repository;

    @Override
    @Transactional
    public long nextNumber() {
        DuatSequence sequence = repository.findByNameForUpdate("DEFAULT").orElseThrow();
        long next = sequence.getLastValue() + 1;
        sequence.setLastValue(next);
        repository.save(sequence);
        log.debug("Generated next DUAT number={}", next);
        return next;
    }
}

