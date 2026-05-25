package com.osf.project.controller;

import com.osf.project.model.ProjectWorkspace;
import com.osf.project.service.ProjectWorkspaceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectWorkspaceController {

    private final ProjectWorkspaceService service;

    public ProjectWorkspaceController(ProjectWorkspaceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ProjectWorkspace>> getAllByCompany(
            @RequestHeader("X-Company-Token") String companyToken) {
        return ResponseEntity.ok(service.getWorkspacesByCompany(companyToken));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectWorkspace> getById(@PathVariable Long id) {
        return service.getWorkspaceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProjectWorkspace> create(
            @RequestHeader("X-Company-Token") String companyToken,
            @Valid @RequestBody ProjectWorkspace workspace) {
        workspace.setCompanyToken(companyToken);
        ProjectWorkspace saved = service.createWorkspace(workspace);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
