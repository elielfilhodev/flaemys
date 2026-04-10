package com.flaemysport.portfolio.dto.project;

import com.flaemysport.portfolio.domain.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ProjectRequest(
        @NotBlank @Size(max = 200) String title,
        @Size(max = 220) String slug,
        @NotBlank @Size(max = 500) String shortDescription,
        @NotBlank String fullDescription,
        @Size(max = 2000) String coverImageUrl,
        List<@Size(max = 2000) String> galleryImages,
        List<@Size(max = 120) String> technologies,
        @Size(max = 120) String category,
        @Size(max = 2000) String repositoryUrl,
        @Size(max = 2000) String liveUrl,
        boolean featured,
        @NotNull ProjectStatus status
) {
}
