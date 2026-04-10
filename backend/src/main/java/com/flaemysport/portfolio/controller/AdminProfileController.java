package com.flaemysport.portfolio.controller;

import com.flaemysport.portfolio.dto.profile.SiteProfileRequest;
import com.flaemysport.portfolio.dto.profile.SiteProfileResponse;
import com.flaemysport.portfolio.service.SiteProfileService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/profile")
@PreAuthorize("hasRole('ADMIN')")
public class AdminProfileController {

    private final SiteProfileService siteProfileService;

    public AdminProfileController(SiteProfileService siteProfileService) {
        this.siteProfileService = siteProfileService;
    }

    @GetMapping
    public SiteProfileResponse get() {
        return siteProfileService.getPublicProfile();
    }

    @PutMapping
    public SiteProfileResponse update(@Valid @RequestBody SiteProfileRequest request) {
        return siteProfileService.update(request);
    }
}
