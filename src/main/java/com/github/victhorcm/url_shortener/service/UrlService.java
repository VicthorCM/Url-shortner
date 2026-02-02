package com.github.victhorcm.url_shortener.service;

import org.springframework.stereotype.Service;

import com.github.victhorcm.url_shortener.exception.UrlNotFoundException;
import com.github.victhorcm.url_shortener.model.Url;
import com.github.victhorcm.url_shortener.repository.UrlRepository;
import com.github.victhorcm.url_shortener.utils.converter.Base62Converter;
@Service
public class UrlService {

    
    private final UrlRepository urlRepository;
    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public Url createShortUrl(String originalUrl) {
        

        if(originalUrl == null || originalUrl.isEmpty()) {
            throw new IllegalArgumentException("Original URL cannot be null or empty");
        }
        
        if (!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://")) {
            throw new IllegalArgumentException("Invalid URL format");
        }

        if (urlRepository.existsByOriginalURL(originalUrl)) {
            return urlRepository.findByOriginalURL(originalUrl).orElseThrow(() -> new UrlNotFoundException("Original URL not found"));
        }

        Url shortUrl = new Url();
        shortUrl.setOriginalURL(originalUrl);
        urlRepository.save(shortUrl);
        String shortCode = Base62Converter.fromBase10(shortUrl.getId());
        shortUrl.setShortCode(shortCode);
        urlRepository.save(shortUrl);


        return shortUrl; 
    }

    public Url getOriginalUrl(String shortCode) {

        if(shortCode == null || shortCode.isEmpty()) {
            throw new IllegalArgumentException("Short code cannot be null or empty");
        }

        if (!shortCode.matches("^[a-zA-Z0-9]+$")) {
            throw new IllegalArgumentException("Invalid short code format");
        }

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("Short URL not found"));

        return url;
    }



}
