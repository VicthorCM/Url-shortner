package com.github.victhorcm.url_shortener.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.victhorcm.url_shortener.model.Url;

public interface UrlRepository extends JpaRepository<Url, Long> {

    Optional<Url> findByShortCode(String shortCode);
    Boolean existsByOriginalURL(String originalURL);
    Optional<Url> findByOriginalURL(String shortCode);
}
