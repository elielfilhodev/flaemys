package com.flaemysport.portfolio.dto.artwork;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ArtworkResponse(
        UUID id,
        String title,
        String slug,
        String description,
        String imageUrl,
        String category,
        List<String> tags,
        boolean featured,
        Instant createdAt,
        Instant updatedAt
) {
}
