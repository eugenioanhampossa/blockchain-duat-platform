package com.gestaoterras.infrastructure.configuration;

import com.gestaoterras.domain.duat.DuatStateMachine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationBeansConfiguration {

    @Bean
    public DuatStateMachine duatStateMachine() {
        return new DuatStateMachine();
    }
}

