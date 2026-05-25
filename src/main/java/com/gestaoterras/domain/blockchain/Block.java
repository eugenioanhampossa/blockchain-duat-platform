package com.gestaoterras.domain.blockchain;

import java.time.Instant;
import java.util.UUID;

public record Block(long index,
                    String operationType,
                    UUID duatId,
                    UUID actorId,
                    Instant timestamp,
                    String previousHash,
                    String hash) {
}

