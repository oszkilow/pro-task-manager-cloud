package com.osf.project.controller;

import com.osf.project.model.ProjectWorkspace;
import com.osf.project.service.ProjectWorkspaceService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProjectWorkspaceController.class)
class ProjectWorkspaceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProjectWorkspaceService service;

    @Test
    @DisplayName("GET /api/projects - Debe responder 200 OK y traer la lista de la empresa")
    void debeRetornarProyectosConHeaderValido() throws Exception {
        when(service.getWorkspacesByCompany("COMPANY-TEST")).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/projects")
                        .header("X-Company-Token", "COMPANY-TEST")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    @DisplayName("POST /api/projects - Debe rechazar la peticion con 400 Bad Request si el nombre viene vacio")
    void debeRechazarPayloadInvalido() throws Exception {
        // Enviamos un JSON vacio "{}" para romper la validacion @NotBlank del modelo
        String jsonInvalido = "{}";

        mockMvc.perform(post("/api/projects")
                        .header("X-Company-Token", "COMPANY-TEST")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonInvalido))
                .andExpect(status().isBadRequest());
    }
}
