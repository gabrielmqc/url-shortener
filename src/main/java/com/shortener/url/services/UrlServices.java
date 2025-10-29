package com.shortener.url.services;

import com.shortener.url.model.Url;
import com.shortener.url.repository.UrlRepositoryJPA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class UrlServices {

    @Autowired
    private UrlRepositoryJPA repositoryJPA;

    public String shortenUrl(String longUrl) {

        String shortUrl = generateShortenUrl();

        Url newUrl = new Url(null, longUrl, shortUrl, LocalDateTime.now().plusDays(7));

        repositoryJPA.save(newUrl);

        return shortUrl;
    }

    public Optional<Url> getByShortUrl(String shortUrl) {
        Optional<Url> urlOpt = repositoryJPA.findByShortUrl(shortUrl);

        if (urlOpt.isPresent()) {
            Url url = urlOpt.get();
            if (url.getExpirationDate().isAfter(LocalDateTime.now())) {
                return Optional.of(url);
            } else {
                repositoryJPA.delete(url);
            }
        }
        return Optional.empty();
    }

    private String generateShortenUrl() {
        String characters = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder shortUrl = new StringBuilder();
        Random random = new Random();
        int length = 5 + random.nextInt(6);
        for (int i = 0; i < length; i++) {
            shortUrl.append(characters.charAt(random.nextInt(characters.length())));
        }

        return shortUrl.toString();
    }
}
