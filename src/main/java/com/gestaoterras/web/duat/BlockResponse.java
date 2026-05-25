package com.gestaoterras.web.duat;

import java.time.Instant;
import java.util.UUID;

public record BlockResponse(long index,
                            String operationType,
                            UUID duatId,
                            UUID actorId,
                            Instant timestamp,
                            String previousHash,
                            String hash) {
}

