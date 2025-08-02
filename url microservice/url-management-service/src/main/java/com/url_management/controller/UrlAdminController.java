package com.url_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.url_management.entity.UrlMapping;
import com.url_management.repository.UrlMappingRepository;

@RestController
@RequestMapping("/api/admin")
public class UrlAdminController {

    @Autowired
    private UrlMappingRepository repository;

    @PostMapping("/create")
    public ResponseEntity<UrlMapping> createShortUrl(@RequestBody UrlMapping mapping) {
    	UrlMapping shortUrl= repository.save(mapping);
        return new ResponseEntity(shortUrl,HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public List<UrlMapping> getAllMappings() {
        return repository.findAll();
    }
    
    @GetMapping("/resolve/{shortUrl}")
    public ResponseEntity<String> resolveShortUrl(@PathVariable String shortUrl) {
        return repository.findByShortUrl(shortUrl)
               .map(mapping -> ResponseEntity.ok(mapping.getLongUrl()))
               .orElse(ResponseEntity.notFound().build());
    }
}
