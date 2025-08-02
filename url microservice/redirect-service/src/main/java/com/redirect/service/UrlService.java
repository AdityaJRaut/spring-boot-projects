package com.redirect.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("URL-SERVICE")
public interface UrlService {

	@GetMapping("/api/admin/resolve/{shortUrl}")
	String getLongUrl(@PathVariable String shortUrl);

}
