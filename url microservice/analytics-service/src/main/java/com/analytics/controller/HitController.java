package com.analytics.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.analytics.entity.HitLog;
import com.analytics.repository.HitLogRepository;

@RestController
@RequestMapping("/api/hit")
public class HitController {

    @Autowired
    private HitLogRepository repository;

    @PostMapping
    public ResponseEntity<String> logHit(@RequestBody HitLog hitLog) {
        hitLog.setTimestamp(LocalDateTime.now());
        repository.save(hitLog);
        return ResponseEntity.ok("Hit logged");
    }

    @GetMapping("/by-city")
    public Map<String, Long> getHitsByCity() {
        List<Object[]> results = repository.countHitsByCity();
        return results.stream().collect(Collectors.toMap(
            r -> (String) r[0],
            r -> (Long) r[1]
        ));
    }

    @GetMapping("/by-url")
    public Map<String, Long> getHitsByShortUrl() {
        List<Object[]> results = repository.countHitsByShortUrl();
        return results.stream().collect(Collectors.toMap(
            r -> (String) r[0],
            r -> (Long) r[1]
        ));
    }
}
