package com.gestaoterras.infrastructure.configuration.openapi;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT")
public class OpenApiConfiguration {

    @Bean
    public OpenAPI openAPI(@Value("${api.info.title:Blockchain DUAT Platform API}") String title,
                           @Value("${api.info.description:Sistema de Gestão de Terras}") String description,
                           @Value("${api.info.version:0.0.1}") String version,
                           @Value("${api.info.contactName:Gestão de Terras Team}") String contactName,
                           @Value("${api.info.contactEmail:}") String contactEmail,
                           @Value("${api.info.contactUrl:}") String contactUrl) {
        return new OpenAPI().info(new Info()
                .title(title)
                .description(description)
                .version(version)
                .contact(new Contact()
                        .name(contactName)
                        .email(contactEmail)
                        .url(contactUrl)));
    }
}
