package com.flaemysport.portfolio.repository;

import com.flaemysport.portfolio.entity.SiteProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SiteProfileRepository extends JpaRepository<SiteProfile, UUID> {
}
