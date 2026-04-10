package com.flaemysport.portfolio.dto.profile;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.Map;

public record SiteProfileRequest(
        @NotBlank @Size(max = 200) String name,
        @NotBlank @Size(max = 500) String headline,
        @NotBlank String bio,
        @Size(max = 2000) String avatarUrl,
        @Size(max = 2000) String heroBannerUrl,
        Map<@Size(max = 40) String, @Size(max = 2000) String> socialLinks,
        List<@Size(max = 120) String> skills
) {
}
