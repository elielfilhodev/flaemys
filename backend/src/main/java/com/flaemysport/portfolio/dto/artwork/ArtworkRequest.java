package com.flaemysport.portfolio.dto.artwork;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ArtworkRequest(
        @NotBlank @Size(max = 200) String title,
        @Size(max = 220) String slug,
        String description,
        @Size(max = 2000) String imageUrl,
        @Size(max = 120) String category,
        List<@Size(max = 80) String> tags,
        boolean featured
) {
}
