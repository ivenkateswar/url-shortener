package com.example.urlshortener.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.repository.UrlRepository;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    public String shortenUrl(String longUrl) {
        String code = UUID.randomUUID().toString().substring(0,6);
        repository.save(new UrlMapping(code, longUrl));
        return code;
    }

    public String getLongUrl(String code) {
        UrlMapping mapping = repository.findById(code).orElse(null);
        if(mapping != null) {
            mapping.setClickCount(mapping.getClickCount() + 1);
            repository.save(mapping);
            return mapping.getLongUrl();
        }
        return null;
    }
}