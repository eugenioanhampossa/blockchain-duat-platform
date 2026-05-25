package com.gestaoterras.domain.blockchain;

import java.util.List;
import java.util.UUID;

public interface BlockchainPort {

    Block append(BlockchainCommand command);

    List<Block> getChain();

    List<Block> findByDuatId(UUID duatId);
}

