package com.flaemysport.portfolio.service;

import com.flaemysport.portfolio.dto.artwork.ArtworkRequest;
import com.flaemysport.portfolio.dto.artwork.ArtworkResponse;
import com.flaemysport.portfolio.entity.Artwork;
import com.flaemysport.portfolio.exception.ResourceNotFoundException;
import com.flaemysport.portfolio.mapper.EntityMappers;
import com.flaemysport.portfolio.repository.ArtworkRepository;
import com.flaemysport.portfolio.util.SlugUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ArtworkService {

    private final ArtworkRepository artworkRepository;

    public ArtworkService(ArtworkRepository artworkRepository) {
        this.artworkRepository = artworkRepository;
    }

    @Transactional(readOnly = true)
    public List<ArtworkResponse> listPublic(String category) {
        List<Artwork> list;
        if (category != null && !category.isBlank()) {
            list = artworkRepository.findByCategoryIgnoreCaseOrderByFeaturedDescCreatedAtDesc(category.trim());
        } else {
            list = artworkRepository.findAllByOrderByFeaturedDescCreatedAtDesc();
        }
        return list.stream().map(EntityMappers::toArtworkResponse).toList();
    }

    @Transactional(readOnly = true)
    public ArtworkResponse getBySlug(String slug) {
        Artwork a = artworkRepository.findBySlug(slug)
                .orElseThrow(() -> ResourceNotFoundException.of("Arte não encontrada"));
        return EntityMappers.toArtworkResponse(a);
    }

    @Transactional(readOnly = true)
    public List<ArtworkResponse> listAllAdmin() {
        return artworkRepository.findAll().stream()
                .sorted((a, b) -> b.getUpdatedAt().compareTo(a.getUpdatedAt()))
                .map(EntityMappers::toArtworkResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ArtworkResponse getById(UUID id) {
        Artwork a = artworkRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Arte não encontrada"));
        return EntityMappers.toArtworkResponse(a);
    }

    @Transactional
    public ArtworkResponse create(ArtworkRequest req) {
        String baseSlug = req.slug() != null && !req.slug().isBlank()
                ? SlugUtil.slugify(req.slug())
                : SlugUtil.slugify(req.title());
        String slug = ensureUniqueSlug(baseSlug, null);
        Artwork a = Artwork.builder()
                .title(req.title())
                .slug(slug)
                .description(req.description())
                .imageUrl(req.imageUrl())
                .category(req.category())
                .tags(req.tags() != null ? new ArrayList<>(req.tags()) : new ArrayList<>())
                .featured(req.featured())
                .build();
        return EntityMappers.toArtworkResponse(artworkRepository.save(a));
    }

    @Transactional
    public ArtworkResponse update(UUID id, ArtworkRequest req) {
        Artwork a = artworkRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Arte não encontrada"));
        String baseSlug = req.slug() != null && !req.slug().isBlank()
                ? SlugUtil.slugify(req.slug())
                : SlugUtil.slugify(req.title());
        if (!baseSlug.equals(a.getSlug())) {
            a.setSlug(ensureUniqueSlug(baseSlug, id));
        }
        a.setTitle(req.title());
        a.setDescription(req.description());
        a.setImageUrl(req.imageUrl());
        a.setCategory(req.category());
        a.setTags(req.tags() != null ? new ArrayList<>(req.tags()) : new ArrayList<>());
        a.setFeatured(req.featured());
        return EntityMappers.toArtworkResponse(artworkRepository.save(a));
    }

    @Transactional
    public void delete(UUID id) {
        if (!artworkRepository.existsById(id)) {
            throw ResourceNotFoundException.of("Arte não encontrada");
        }
        artworkRepository.deleteById(id);
    }

    private String ensureUniqueSlug(String base, UUID excludeId) {
        String candidate = base;
        int i = 0;
        while (true) {
            boolean exists = excludeId == null
                    ? artworkRepository.existsBySlug(candidate)
                    : artworkRepository.existsBySlugAndIdNot(candidate, excludeId);
            if (!exists) {
                return candidate;
            }
            i++;
            candidate = base + "-" + i;
            if (i > 100) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Não foi possível gerar slug único");
            }
        }
    }
}
