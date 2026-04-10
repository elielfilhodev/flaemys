package com.flaemysport.portfolio.repository;

import com.flaemysport.portfolio.domain.ProjectStatus;
import com.flaemysport.portfolio.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {

    Optional<Project> findBySlug(String slug);

    List<Project> findByStatusOrderByFeaturedDescCreatedAtDesc(ProjectStatus status);

    List<Project> findByStatusAndCategoryIgnoreCaseOrderByFeaturedDescCreatedAtDesc(
            ProjectStatus status, String category);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    boolean existsBySlug(String slug);
}
