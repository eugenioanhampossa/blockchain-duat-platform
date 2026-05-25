package com.gestaoterras.integration;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuthIntegrationTest extends AbstractIntegrationTest {

    @Test
    void shouldRegisterLoginAndReadCurrentUser() throws Exception {
        String registerBody = objectMapper.writeValueAsString(java.util.Map.of(
                "username", "tecnico-auth",
                "email", "tecnico-auth@test.com",
                "fullName", "Tecnico Auth",
                "password", "Password123!"
        ));

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.username").value("tecnico-auth"))
                .andExpect(jsonPath("$.data.role").value("TECNICO"));

        String accessToken = loginAndGetAccessToken("tecnico-auth", "Password123!");

        mockMvc.perform(get("/api/auth/me")
                        .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.username").value("tecnico-auth"))
                .andExpect(jsonPath("$.data.role").value("TECNICO"));
    }
}

