package com.shortener.url.controller;

import com.shortener.url.model.Url;
import com.shortener.url.services.UrlServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/")
public class UrlController {

    @Autowired
    private UrlServices urlServices;

    @PostMapping("/shorten")
    public ResponseEntity<Map<String, String>> getShorten(@RequestBody Map<String, String> longUrl) {
        String shortUrl = urlServices.shortenUrl(longUrl.get("url"));
        Map<String, String> shortUrlMap = new HashMap<>();
        String BASE_URL = "http://localhost:8080/";
        shortUrlMap.put("url", BASE_URL + shortUrl);
        return ResponseEntity.ok(shortUrlMap);
    }


    @GetMapping("{shortUrl}")
    public ResponseEntity<Object> redirectToOriginalUrl(@PathVariable String shortUrl) {
        Optional<Url> urlOpt = urlServices.getByShortUrl(shortUrl);

        if (urlOpt.isPresent()) {
            Url url = urlOpt.get();
            System.out.println("Redirecting: " + url.getLongUrl());
            return ResponseEntity.status(302)
                    .location(URI.create(url.getLongUrl()))
                    .build();
        }
        System.out.println("Nao encontrada ou expirada");
        return ResponseEntity.notFound().build();
    }
}
