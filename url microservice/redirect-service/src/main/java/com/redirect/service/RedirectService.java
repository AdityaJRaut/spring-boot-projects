package com.redirect.service;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.redirect.entity.CityResponse;
import com.redirect.entity.HitLog;

@Service
public class RedirectService {

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	private UrlService urlService;
	
	@Value("${url.admin-service}")
	private String adminServiceUrl;

	@Value("${url.analytics-service}")
	private String analyticsServiceUrl;

	public ResponseEntity<?> handleRedirect(String shortUrl, String ipAddress) {
		// Call Admin Service to get the long URL
		//String longUrl = restTemplate.getForObject(adminServiceUrl + "/api/admin/resolve/" + shortUrl, String.class);
		String longUrl = urlService.getLongUrl(shortUrl);
		System.out.println(longUrl);
		if (longUrl == null || longUrl.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Short URL not found");
		}

		// Get city using IP (you can use ip-api.com/json/{ip})
//		CityResponse cityResponse = restTemplate
//				.getForObject("http://ip-api.com/json/" + ipAddress + "?fields=city", CityResponse.class);
//		System.out.println("City Response: " + cityResponse);
//		
//		System.out.println("Extracted City: " + city);
		WebClient webClient = WebClient.create();

		CityResponse response = webClient.get()
		    .uri("http://ip-api.com/json/" + ipAddress + "?fields=city")
		    .retrieve()
		    .bodyToMono(CityResponse.class)
		    .block();
		String city = response.getCity();
		System.out.println(response.getCity());
		// Send hit info to analytics service
		HitLog log = new HitLog(shortUrl, city);
		restTemplate.postForObject(analyticsServiceUrl + "/api/hit", log, String.class);

		// Redirect
		HttpHeaders headers = new HttpHeaders();
		headers.setLocation(URI.create(longUrl));
		return new ResponseEntity<>(headers, HttpStatus.FOUND);
	}
}
