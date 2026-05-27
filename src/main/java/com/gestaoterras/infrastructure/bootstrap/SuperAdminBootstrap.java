package com.gestaoterras.infrastructure.bootstrap;

import com.gestaoterras.application.user.UserService;
import com.gestaoterras.infrastructure.configuration.ApplicationProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SuperAdminBootstrap implements ApplicationRunner {

    private final UserService userService;
    private final ApplicationProperties applicationProperties;

    @Override
    public void run(ApplicationArguments args) {
        ApplicationProperties.SuperAdmin superAdmin = applicationProperties.bootstrap().superAdmin();
        userService.bootstrapSuperAdmin(superAdmin.username(), superAdmin.email(), superAdmin.fullName(), superAdmin.password());
        log.info("Super admin bootstrap completed for username {}", superAdmin.username());
    }
}
