package com.flaemysport.portfolio.controller;

import com.flaemysport.portfolio.dto.artwork.ArtworkResponse;
import com.flaemysport.portfolio.service.ArtworkService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/artworks")
public class PublicArtworkController {

    private final ArtworkService artworkService;

    public PublicArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @GetMapping
    public List<ArtworkResponse> list(@RequestParam(required = false) String category) {
        return artworkService.listPublic(category);
    }

    @GetMapping("/{slug}")
    public ArtworkResponse get(@PathVariable String slug) {
        return artworkService.getBySlug(slug);
    }
}
