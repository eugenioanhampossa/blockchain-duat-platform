package com.gestaoterras.web.auth;

import com.gestaoterras.application.user.AuthTokens;
import com.gestaoterras.domain.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserWebMapper {

    UserResponse toResponse(User user);

    @Mapping(target = "user", source = "user")
    @Mapping(target = "accessToken", source = "tokens.accessToken")
    @Mapping(target = "refreshToken", source = "tokens.refreshToken")
    @Mapping(target = "accessTokenExpiresAt", source = "tokens.accessTokenExpiresAt")
    @Mapping(target = "refreshTokenExpiresAt", source = "tokens.refreshTokenExpiresAt")
    AuthResponse toAuthResponse(AuthTokens tokens, UserResponse user);
}

