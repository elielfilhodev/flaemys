package com.flaemysport.portfolio.service;

import com.flaemysport.portfolio.domain.ProjectStatus;
import com.flaemysport.portfolio.dto.project.ProjectRequest;
import com.flaemysport.portfolio.dto.project.ProjectResponse;
import com.flaemysport.portfolio.entity.Project;
import com.flaemysport.portfolio.exception.ResourceNotFoundException;
import com.flaemysport.portfolio.mapper.EntityMappers;
import com.flaemysport.portfolio.repository.ProjectRepository;
import com.flaemysport.portfolio.util.SlugUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> listPublished(String category) {
        List<Project> list;
        if (category != null && !category.isBlank()) {
            list = projectRepository.findByStatusAndCategoryIgnoreCaseOrderByFeaturedDescCreatedAtDesc(
                    ProjectStatus.PUBLISHED, category.trim());
        } else {
            list = projectRepository.findByStatusOrderByFeaturedDescCreatedAtDesc(ProjectStatus.PUBLISHED);
        }
        return list.stream().map(EntityMappers::toProjectResponse).toList();
    }

    @Transactional(readOnly = true)
    public ProjectResponse getPublishedBySlug(String slug) {
        Project p = projectRepository.findBySlug(slug)
                .filter(x -> x.getStatus() == ProjectStatus.PUBLISHED)
                .orElseThrow(() -> ResourceNotFoundException.of("Projeto não encontrado"));
        return EntityMappers.toProjectResponse(p);
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> listAllAdmin() {
        return projectRepository.findAll().stream()
                .sorted((a, b) -> b.getUpdatedAt().compareTo(a.getUpdatedAt()))
                .map(EntityMappers::toProjectResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProjectResponse getById(UUID id) {
        Project p = projectRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Projeto não encontrado"));
        return EntityMappers.toProjectResponse(p);
    }

    @Transactional
    public ProjectResponse create(ProjectRequest req) {
        String baseSlug = req.slug() != null && !req.slug().isBlank()
                ? SlugUtil.slugify(req.slug())
                : SlugUtil.slugify(req.title());
        String slug = ensureUniqueSlug(baseSlug, null);
        Project p = Project.builder()
                .title(req.title())
                .slug(slug)
                .shortDescription(req.shortDescription())
                .fullDescription(req.fullDescription())
                .coverImageUrl(req.coverImageUrl())
                .galleryImages(req.galleryImages() != null ? new ArrayList<>(req.galleryImages()) : new ArrayList<>())
                .technologies(req.technologies() != null ? new ArrayList<>(req.technologies()) : new ArrayList<>())
                .category(req.category())
                .repositoryUrl(req.repositoryUrl())
                .liveUrl(req.liveUrl())
                .featured(req.featured())
                .status(req.status())
                .build();
        return EntityMappers.toProjectResponse(projectRepository.save(p));
    }

    @Transactional
    public ProjectResponse update(UUID id, ProjectRequest req) {
        Project p = projectRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Projeto não encontrado"));
        String baseSlug = req.slug() != null && !req.slug().isBlank()
                ? SlugUtil.slugify(req.slug())
                : SlugUtil.slugify(req.title());
        if (!baseSlug.equals(p.getSlug())) {
            p.setSlug(ensureUniqueSlug(baseSlug, id));
        }
        p.setTitle(req.title());
        p.setShortDescription(req.shortDescription());
        p.setFullDescription(req.fullDescription());
        p.setCoverImageUrl(req.coverImageUrl());
        p.setGalleryImages(req.galleryImages() != null ? new ArrayList<>(req.galleryImages()) : new ArrayList<>());
        p.setTechnologies(req.technologies() != null ? new ArrayList<>(req.technologies()) : new ArrayList<>());
        p.setCategory(req.category());
        p.setRepositoryUrl(req.repositoryUrl());
        p.setLiveUrl(req.liveUrl());
        p.setFeatured(req.featured());
        p.setStatus(req.status());
        return EntityMappers.toProjectResponse(projectRepository.save(p));
    }

    @Transactional
    public void delete(UUID id) {
        if (!projectRepository.existsById(id)) {
            throw ResourceNotFoundException.of("Projeto não encontrado");
        }
        projectRepository.deleteById(id);
    }

    private String ensureUniqueSlug(String base, UUID excludeId) {
        String candidate = base;
        int i = 0;
        while (true) {
            boolean exists = excludeId == null
                    ? projectRepository.existsBySlug(candidate)
                    : projectRepository.existsBySlugAndIdNot(candidate, excludeId);
            if (!exists) {
                return candidate;
            }
            i++;
            candidate = base + "-" + i;
            if (i > 100) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Não foi possível gerar slug único");
            }
        }
    }
}
