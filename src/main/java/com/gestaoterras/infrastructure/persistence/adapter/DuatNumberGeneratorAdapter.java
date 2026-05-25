package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.duat.DuatNumberGenerator;
import com.gestaoterras.infrastructure.persistence.entity.DuatSequenceJpaEntity;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataDuatSequenceRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DuatNumberGeneratorAdapter implements DuatNumberGenerator {

    private final SpringDataDuatSequenceRepository repository;

    public DuatNumberGeneratorAdapter(SpringDataDuatSequenceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public long nextNumber() {
        DuatSequenceJpaEntity sequence = repository.findByNameForUpdate("DEFAULT").orElseThrow();
        long next = sequence.getLastValue() + 1;
        sequence.setLastValue(next);
        repository.save(sequence);
        return next;
    }
}

