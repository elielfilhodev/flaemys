package com.flaemysport.portfolio.controller;

import com.flaemysport.portfolio.dto.profile.SiteProfileResponse;
import com.flaemysport.portfolio.service.SiteProfileService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/profile")
public class PublicProfileController {

    private final SiteProfileService siteProfileService;

    public PublicProfileController(SiteProfileService siteProfileService) {
        this.siteProfileService = siteProfileService;
    }

    @GetMapping
    public SiteProfileResponse get() {
        return siteProfileService.getPublicProfile();
    }
}
