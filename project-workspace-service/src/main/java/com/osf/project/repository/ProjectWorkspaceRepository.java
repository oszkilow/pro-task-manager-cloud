package com.osf.project.repository;

import com.osf.project.model.ProjectWorkspace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectWorkspaceRepository extends JpaRepository<ProjectWorkspace, Long> {
    // Filtro nativo automatizado para no mezclar datos de distintas empresas
    List<ProjectWorkspace> findByCompanyToken(String companyToken);
}
