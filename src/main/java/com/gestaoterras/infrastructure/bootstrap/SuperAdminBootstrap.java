package com.gestaoterras.infrastructure.bootstrap;

import com.gestaoterras.application.user.UserService;
import com.gestaoterras.infrastructure.configuration.ApplicationProperties;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class SuperAdminBootstrap implements ApplicationRunner {

    private final UserService userService;
    private final ApplicationProperties applicationProperties;

    public SuperAdminBootstrap(UserService userService, ApplicationProperties applicationProperties) {
        this.userService = userService;
        this.applicationProperties = applicationProperties;
    }

    @Override
    public void run(ApplicationArguments args) {
        ApplicationProperties.SuperAdmin superAdmin = applicationProperties.bootstrap().superAdmin();
        userService.bootstrapSuperAdmin(superAdmin.username(), superAdmin.email(), superAdmin.fullName(), superAdmin.password());
    }
}

