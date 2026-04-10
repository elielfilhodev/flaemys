package com.flaemysport.portfolio.repository;

import com.flaemysport.portfolio.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ArtworkRepository extends JpaRepository<Artwork, UUID> {

    Optional<Artwork> findBySlug(String slug);

    List<Artwork> findAllByOrderByFeaturedDescCreatedAtDesc();

    List<Artwork> findByCategoryIgnoreCaseOrderByFeaturedDescCreatedAtDesc(String category);

    boolean existsBySlugAndIdNot(String slug, UUID id);

    boolean existsBySlug(String slug);
}
