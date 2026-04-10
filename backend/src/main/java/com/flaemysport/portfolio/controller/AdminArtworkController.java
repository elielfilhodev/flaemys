package com.flaemysport.portfolio.controller;

import com.flaemysport.portfolio.dto.artwork.ArtworkRequest;
import com.flaemysport.portfolio.dto.artwork.ArtworkResponse;
import com.flaemysport.portfolio.service.ArtworkService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/artworks")
@PreAuthorize("hasRole('ADMIN')")
public class AdminArtworkController {

    private final ArtworkService artworkService;

    public AdminArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @GetMapping
    public List<ArtworkResponse> list() {
        return artworkService.listAllAdmin();
    }

    @GetMapping("/{id}")
    public ArtworkResponse get(@PathVariable UUID id) {
        return artworkService.getById(id);
    }

    @PostMapping
    public ResponseEntity<ArtworkResponse> create(@Valid @RequestBody ArtworkRequest request) {
        return ResponseEntity.ok(artworkService.create(request));
    }

    @PutMapping("/{id}")
    public ArtworkResponse update(@PathVariable UUID id, @Valid @RequestBody ArtworkRequest request) {
        return artworkService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        artworkService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
