package com.gestaoterras.domain.blockchain;

import java.time.Instant;
import java.util.UUID;

public record BlockchainCommand(String operationType, UUID duatId, UUID actorId, Instant timestamp) {

    public static BlockchainCommand create(String operationType, UUID duatId, UUID actorId) {
        return new BlockchainCommand(operationType, duatId, actorId, Instant.now());
    }
}

