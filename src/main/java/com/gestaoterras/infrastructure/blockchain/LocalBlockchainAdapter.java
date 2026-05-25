package com.gestaoterras.infrastructure.blockchain;

import com.gestaoterras.domain.blockchain.Block;
import com.gestaoterras.domain.blockchain.BlockchainCommand;
import com.gestaoterras.domain.blockchain.BlockchainPort;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class LocalBlockchainAdapter implements BlockchainPort {

    private final List<Block> chain = new CopyOnWriteArrayList<>();

    public LocalBlockchainAdapter() {
        chain.add(createGenesisBlock());
    }

    @Override
    public synchronized Block append(BlockchainCommand command) {
        Block previous = chain.getLast();
        long index = previous.index() + 1;
        String hash = hash(index, command.operationType(), command.duatId(), command.actorId(), command.timestamp(), previous.hash());
        Block block = new Block(index, command.operationType(), command.duatId(), command.actorId(), command.timestamp(), previous.hash(), hash);
        chain.add(block);
        return block;
    }

    @Override
    public List<Block> getChain() {
        return List.copyOf(chain);
    }

    @Override
    public List<Block> findByDuatId(UUID duatId) {
        return chain.stream()
                .filter(block -> duatId.equals(block.duatId()))
                .toList();
    }

    private Block createGenesisBlock() {
        Instant timestamp = Instant.EPOCH;
        String hash = hash(0L, "GENESIS", null, null, timestamp, "0");
        return new Block(0L, "GENESIS", null, null, timestamp, "0", hash);
    }

    private String hash(long index,
                        String operationType,
                        UUID duatId,
                        UUID actorId,
                        Instant timestamp,
                        String previousHash) {
        String payload = index + "|" + operationType + "|" + duatId + "|" + actorId + "|" + timestamp + "|" + previousHash;
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest(payload.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 algorithm unavailable", ex);
        }
    }
}

