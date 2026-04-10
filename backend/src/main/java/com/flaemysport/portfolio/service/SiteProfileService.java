package com.flaemysport.portfolio.service;

import com.flaemysport.portfolio.dto.profile.SiteProfileRequest;
import com.flaemysport.portfolio.dto.profile.SiteProfileResponse;
import com.flaemysport.portfolio.entity.SiteProfile;
import com.flaemysport.portfolio.mapper.EntityMappers;
import com.flaemysport.portfolio.repository.SiteProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.UUID;

@Service
public class SiteProfileService {

    public static final UUID PROFILE_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final SiteProfileRepository siteProfileRepository;

    public SiteProfileService(SiteProfileRepository siteProfileRepository) {
        this.siteProfileRepository = siteProfileRepository;
    }

    @Transactional(readOnly = true)
    public SiteProfileResponse getPublicProfile() {
        SiteProfile s = siteProfileRepository.findById(PROFILE_ID).orElseGet(this::defaultProfile);
        return EntityMappers.toProfileResponse(s);
    }

    @Transactional
    public SiteProfileResponse update(SiteProfileRequest req) {
        SiteProfile s = siteProfileRepository.findById(PROFILE_ID).orElseGet(() ->
                SiteProfile.builder().id(PROFILE_ID).build());
        s.setName(req.name());
        s.setHeadline(req.headline());
        s.setBio(req.bio());
        s.setAvatarUrl(req.avatarUrl());
        s.setHeroBannerUrl(req.heroBannerUrl());
        s.setSocialLinks(req.socialLinks() != null ? new LinkedHashMap<>(req.socialLinks()) : new LinkedHashMap<>());
        s.setSkills(req.skills() != null ? new ArrayList<>(req.skills()) : new ArrayList<>());
        return EntityMappers.toProfileResponse(siteProfileRepository.save(s));
    }

    private SiteProfile defaultProfile() {
        SiteProfile s = SiteProfile.builder()
                .id(PROFILE_ID)
                .name("Seu Nome")
                .headline("Desenvolvedor & Artista Digital")
                .bio("Atualize seu perfil no painel /creator.")
                .socialLinks(new LinkedHashMap<>())
                .skills(new ArrayList<>())
                .build();
        s.setUpdatedAt(Instant.now());
        return s;
    }
}
