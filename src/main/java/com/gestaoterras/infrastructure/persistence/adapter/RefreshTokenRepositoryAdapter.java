package com.gestaoterras.infrastructure.persistence.adapter;

import com.gestaoterras.domain.user.RefreshToken;
import com.gestaoterras.domain.user.RefreshTokenRepository;
import com.gestaoterras.infrastructure.persistence.mapper.RefreshTokenPersistenceMapper;
import com.gestaoterras.infrastructure.persistence.repository.SpringDataRefreshTokenRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class RefreshTokenRepositoryAdapter implements RefreshTokenRepository {

    private final SpringDataRefreshTokenRepository repository;
    private final RefreshTokenPersistenceMapper mapper;

    public RefreshTokenRepositoryAdapter(SpringDataRefreshTokenRepository repository, RefreshTokenPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public RefreshToken save(RefreshToken refreshToken) {
        return mapper.toDomain(repository.save(mapper.toEntity(refreshToken)));
    }

    @Override
    public Optional<RefreshToken> findByTokenId(String tokenId) {
        return repository.findByTokenId(tokenId).map(mapper::toDomain);
    }

    @Override
    public void revokeAllByUserId(UUID userId) {
        repository.findByUserId(userId).forEach(entity -> {
            entity.setRevokedAt(java.time.Instant.now());
            repository.save(entity);
        });
    }
}

