package com.osf.project.service;

import com.osf.project.model.ProjectWorkspace;
import com.osf.project.repository.ProjectWorkspaceRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjectWorkspaceServiceTest {

    @Mock
    private ProjectWorkspaceRepository repository;

    @InjectMocks
    private ProjectWorkspaceService service;

    @Test
    @DisplayName("Debe guardar un espacio de trabajo correctamente")
    void debeGuardarEspacioDeTrabajo() {
        // Arrange (Preparar datos)
        ProjectWorkspace workspace = new ProjectWorkspace();
        workspace.setName("Ecosistema Cloud");
        workspace.setDescription("Proyecto de Microservicios");
        workspace.setCompanyToken("COMP-XYZ-2026");

        when(repository.save(any(ProjectWorkspace.class))).thenReturn(workspace);

        // Act (Ejecutar el metodo)
        ProjectWorkspace guardado = service.createWorkspace(workspace);

        // Assert (Verificar resultados)
        assertThat(guardado).isNotNull();
        assertThat(guardado.getName()).isEqualTo("Ecosistema Cloud");
        assertThat(guardado.getCompanyToken()).isEqualTo("COMP-XYZ-2026");
        verify(repository, times(1)).save(workspace);
    }

    @Test
    @DisplayName("Debe retornar una lista filtrada por el Token de la Empresa")
    void debeFiltrarPorCompanyToken() {
        // Arrange
        ProjectWorkspace ws = new ProjectWorkspace();
        ws.setCompanyToken("CORP-123");
        when(repository.findByCompanyToken("CORP-123")).thenReturn(List.of(ws));

        // Act
        List<ProjectWorkspace> resultado = service.getWorkspacesByCompany("CORP-123");

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getCompanyToken()).isEqualTo("CORP-123");
        verify(repository, times(1)).findByCompanyToken("CORP-123");
    }
}
