package com.gestaoterras.domain.user;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository {

    RefreshToken save(RefreshToken refreshToken);

    Optional<RefreshToken> findByTokenId(String tokenId);

    void revokeAllByUserId(UUID userId);
}

