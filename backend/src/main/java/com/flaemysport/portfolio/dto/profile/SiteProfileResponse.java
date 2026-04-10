package com.flaemysport.portfolio.dto.profile;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record SiteProfileResponse(
        UUID id,
        String name,
        String headline,
        String bio,
        String avatarUrl,
        String heroBannerUrl,
        Map<String, String> socialLinks,
        List<String> skills,
        Instant updatedAt
) {
}
