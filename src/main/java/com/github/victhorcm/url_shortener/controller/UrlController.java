package com.github.victhorcm.url_shortener.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.victhorcm.url_shortener.service.UrlService;

@RestController
@RequestMapping("/api/short_url")
public class UrlController {

    @Autowired
    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<String> createShortUrl(String originalUrl) {
        var shortUrl = urlService.createShortUrl(originalUrl);
        return ResponseEntity.status(201).body(shortUrl.getShortCode());
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginalUrl( @PathVariable String shortCode) {
        var url = urlService.getOriginalUrl(shortCode);
        return ResponseEntity.status(302).header("Location", url.getOriginalURL()).build();
    }

}
