package com.analytics.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.analytics.entity.HitLog;

public interface HitLogRepository extends JpaRepository<HitLog, Long> {

    @Query("SELECT h.city, COUNT(h) FROM HitLog h GROUP BY h.city")
    List<Object[]> countHitsByCity();

    @Query("SELECT h.shortUrl, COUNT(h) FROM HitLog h GROUP BY h.shortUrl")
    List<Object[]> countHitsByShortUrl();
}
