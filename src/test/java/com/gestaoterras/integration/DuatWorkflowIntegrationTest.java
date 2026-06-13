package com.gestaoterras.integration;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class DuatWorkflowIntegrationTest extends AbstractIntegrationTest {

    @Test
    void shouldSubmitAnalyzeApproveAndPublishDuat() throws Exception {
        String superAdminToken = loginAndGetAccessToken("superadmin", "ChangeMe123!");

        String supervisorBody = objectMapper.writeValueAsString(java.util.Map.of(
                "username", "supervisor1",
                "email", "supervisor1@test.com",
                "fullName", "Supervisor One",
                "password", "Password123!",
                "role", "SUPERVISOR"
        ));

        mockMvc.perform(post("/api/auth/users")
                        .header("Authorization", "Bearer " + superAdminToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(supervisorBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.role").value("SUPERVISOR"));

        String tecnicoBody = objectMapper.writeValueAsString(java.util.Map.of(
                "username", "tecnico1",
                "email", "tecnico1@test.com",
                "fullName", "Tecnico One",
                "password", "Password123!"
        ));

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(tecnicoBody))
                .andExpect(status().isCreated());

        String tecnicoToken = loginAndGetAccessToken("tecnico1", "Password123!");
        String supervisorToken = loginAndGetAccessToken("supervisor1", "Password123!");

        String citizenBody = objectMapper.writeValueAsString(java.util.Map.of(
                "fullName", "Maria Silva",
                "nuit", "123456789",
                "identityCard", "123456789012A"
        ));

        String citizenResponse = mockMvc.perform(post("/api/citizens")
                        .header("Authorization", "Bearer " + tecnicoToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(citizenBody))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        String citizenId = objectMapper.readTree(citizenResponse).path("data").path("id").asText();

        String duatBody = objectMapper.writeValueAsString(java.util.Map.of(
                "citizenId", citizenId,
                "duatNumber", "DUAT-2026-001",
                "province", "Maputo",
                "district", "Boane",
                "neighborhood", "Matola Rio",
                "block", "Q1",
                "landPlotNumber", "T-100",
                "area", 1500.50,
                "coordinates", "-25.9200,32.5000"
        ));

        String submitResponse = mockMvc.perform(post("/api/duats")
                        .header("Authorization", "Bearer " + tecnicoToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(duatBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.status").value("SUBMETIDO"))
                .andExpect(jsonPath("$.data.duatNumber").value("DUAT-2026-001"))
                .andExpect(jsonPath("$.data.citizen.nuit").value("123456789"))
                .andExpect(jsonPath("$.data.citizen.identityCard").value("123456789012A"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode submitJson = objectMapper.readTree(submitResponse);
        String duatId = submitJson.path("data").path("id").asText();
        String duatNumber = submitJson.path("data").path("duatNumber").asText();

        mockMvc.perform(post("/api/duats/" + duatId + "/analysis")
                        .header("Authorization", "Bearer " + supervisorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"details\":\"Iniciado\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("EM_ANALISE"));

        mockMvc.perform(post("/api/duats/" + duatId + "/approve")
                        .header("Authorization", "Bearer " + supervisorToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"details\":\"Aprovado\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.status").value("APROVADO"));

        mockMvc.perform(get("/api/public/duats").param("duatNumber", duatNumber))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].status").value("APROVADO"));

        mockMvc.perform(get("/api/duats")
                        .header("Authorization", "Bearer " + supervisorToken)
                        .param("citizenId", citizenId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content.length()").value(1))
                .andExpect(jsonPath("$.data.content[0].id").value(duatId))
                .andExpect(jsonPath("$.data.content[0].citizen.id").value(citizenId));

        mockMvc.perform(get("/api/duats/" + duatId + "/audit")
                        .header("Authorization", "Bearer " + supervisorToken))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.length()").value(3));
    }

    @Test
    void shouldRejectInvalidMozambicanDocumentIdentifiers() throws Exception {
        String tecnicoBody = objectMapper.writeValueAsString(java.util.Map.of(
                "username", "tecnico2",
                "email", "tecnico2@test.com",
                "fullName", "Tecnico Two",
                "password", "Password123!"
        ));

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(tecnicoBody))
                .andExpect(status().isCreated());

        String tecnicoToken = loginAndGetAccessToken("tecnico2", "Password123!");

        String citizenBody = objectMapper.writeValueAsString(java.util.Map.of(
                "fullName", "Maria Silva",
                "nuit", "12345",
                "identityCard", "1234567890123"
        ));

        mockMvc.perform(post("/api/citizens")
                        .header("Authorization", "Bearer " + tecnicoToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(citizenBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.nuit").exists())
                .andExpect(jsonPath("$.fieldErrors.identityCard").exists());
    }
}
