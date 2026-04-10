package com.flaemysport.portfolio.dto.project;

import com.flaemysport.portfolio.domain.ProjectStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ProjectResponse(
        UUID id,
        String title,
        String slug,
        String shortDescription,
        String fullDescription,
        String coverImageUrl,
        List<String> galleryImages,
        List<String> technologies,
        String category,
        String repositoryUrl,
        String liveUrl,
        boolean featured,
        ProjectStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}
