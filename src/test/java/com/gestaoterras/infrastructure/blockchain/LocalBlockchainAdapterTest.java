package com.gestaoterras.infrastructure.blockchain;

import com.gestaoterras.domain.blockchain.Block;
import com.gestaoterras.domain.blockchain.BlockchainCommand;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class LocalBlockchainAdapterTest {

    @Test
    void shouldLinkBlocksWithPreviousHash() {
        LocalBlockchainAdapter adapter = new LocalBlockchainAdapter();
        UUID duatId = UUID.randomUUID();
        UUID actorId = UUID.randomUUID();

        Block first = adapter.append(BlockchainCommand.create("SUBMIT", duatId, actorId));
        Block second = adapter.append(BlockchainCommand.create("APPROVE", duatId, actorId));

        assertEquals(first.hash(), second.previousHash());
        assertNotEquals(first.hash(), second.hash());
        assertEquals(List.of(first, second), adapter.findByDuatId(duatId));
    }
}

