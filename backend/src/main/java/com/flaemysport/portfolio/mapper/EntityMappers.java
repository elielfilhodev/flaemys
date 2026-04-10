package com.flaemysport.portfolio.mapper;

import com.flaemysport.portfolio.dto.artwork.ArtworkResponse;
import com.flaemysport.portfolio.dto.profile.SiteProfileResponse;
import com.flaemysport.portfolio.dto.project.ProjectResponse;
import com.flaemysport.portfolio.entity.Artwork;
import com.flaemysport.portfolio.entity.Project;
import com.flaemysport.portfolio.entity.SiteProfile;

public final class EntityMappers {

    private EntityMappers() {
    }

    public static ProjectResponse toProjectResponse(Project p) {
        return new ProjectResponse(
                p.getId(),
                p.getTitle(),
                p.getSlug(),
                p.getShortDescription(),
                p.getFullDescription(),
                p.getCoverImageUrl(),
                p.getGalleryImages(),
                p.getTechnologies(),
                p.getCategory(),
                p.getRepositoryUrl(),
                p.getLiveUrl(),
                p.isFeatured(),
                p.getStatus(),
                p.getCreatedAt(),
                p.getUpdatedAt()
        );
    }

    public static ArtworkResponse toArtworkResponse(Artwork a) {
        return new ArtworkResponse(
                a.getId(),
                a.getTitle(),
                a.getSlug(),
                a.getDescription(),
                a.getImageUrl(),
                a.getCategory(),
                a.getTags(),
                a.isFeatured(),
                a.getCreatedAt(),
                a.getUpdatedAt()
        );
    }

    public static SiteProfileResponse toProfileResponse(SiteProfile s) {
        return new SiteProfileResponse(
                s.getId(),
                s.getName(),
                s.getHeadline(),
                s.getBio(),
                s.getAvatarUrl(),
                s.getHeroBannerUrl(),
                s.getSocialLinks(),
                s.getSkills(),
                s.getUpdatedAt()
        );
    }
}
