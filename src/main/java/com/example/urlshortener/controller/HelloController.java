package com.example.urlshortener.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.urlshortener.model.UrlRequest;
import com.example.urlshortener.model.UrlResponse;
import com.example.urlshortener.service.UrlService;

@RestController
public class HelloController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/shorten")
    public UrlResponse shorten(@RequestBody UrlRequest request) {
        String code = urlService.shortenUrl(request.getLongUrl());
        return new UrlResponse("http://localhost:8080/" + code);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {

        String longUrl = urlService.getLongUrl(code);

        if (longUrl == null) {
            return ResponseEntity.notFound().build();
        }

         return ResponseEntity.status(302)
            .header("Location", longUrl)
            .build();
}
}