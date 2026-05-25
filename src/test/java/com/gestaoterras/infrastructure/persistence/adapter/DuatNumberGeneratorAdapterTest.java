package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.infrastructure.persistence.entity.DuatSequenceJpaEntity;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataDuatSequenceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DuatNumberGeneratorAdapterTest {

    @Mock
    private SpringDataDuatSequenceRepository repository;

    @InjectMocks
    private DuatNumberGeneratorAdapter adapter;

    @Test
    void shouldIncrementSequentialNumber() {
        DuatSequenceJpaEntity entity = new DuatSequenceJpaEntity();
        entity.setName("DEFAULT");
        entity.setLastValue(99L);

        when(repository.findByNameForUpdate("DEFAULT")).thenReturn(Optional.of(entity));
        when(repository.save(any(DuatSequenceJpaEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        long next = adapter.nextNumber();

        assertEquals(100L, next);
        assertEquals(100L, entity.getLastValue());
        verify(repository).findByNameForUpdate("DEFAULT");
        verify(repository).save(entity);
    }
}

