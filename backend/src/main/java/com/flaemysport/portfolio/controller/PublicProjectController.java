package com.flaemysport.portfolio.controller;

import com.flaemysport.portfolio.dto.project.ProjectResponse;
import com.flaemysport.portfolio.service.ProjectService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/projects")
public class PublicProjectController {

    private final ProjectService projectService;

    public PublicProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public List<ProjectResponse> list(@RequestParam(required = false) String category) {
        return projectService.listPublished(category);
    }

    @GetMapping("/{slug}")
    public ProjectResponse get(@PathVariable String slug) {
        return projectService.getPublishedBySlug(slug);
    }
}
