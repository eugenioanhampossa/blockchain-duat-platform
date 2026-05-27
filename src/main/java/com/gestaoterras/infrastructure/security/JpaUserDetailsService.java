package com.gestaoterras.infrastructure.security;

import com.gestaoterras.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class JpaUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.debug("Loading user details for username={}", username);
        return userRepository.findByUsername(username)
                .map(user -> new AuthenticatedUserPrincipal(
                        user.getId(),
                        user.getUsername(),
                        user.getPasswordHash(),
                        user.getRole(),
                        user.isActive()
                ))
                .orElseThrow(() -> {
                    log.warn("User details not found for username={}", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });
    }
}

