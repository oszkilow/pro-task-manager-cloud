package com.osf.project.service;

import com.osf.project.model.ProjectWorkspace;
import com.osf.project.repository.ProjectWorkspaceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class ProjectWorkspaceService {

    private final ProjectWorkspaceRepository repository;

    public ProjectWorkspaceService(ProjectWorkspaceRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ProjectWorkspace> getWorkspacesByCompany(String companyToken) {
        return repository.findByCompanyToken(companyToken);
    }

    @Transactional(readOnly = true)
    public Optional<ProjectWorkspace> getWorkspaceById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public ProjectWorkspace createWorkspace(ProjectWorkspace workspace) {
        return repository.save(workspace);
    }
}
