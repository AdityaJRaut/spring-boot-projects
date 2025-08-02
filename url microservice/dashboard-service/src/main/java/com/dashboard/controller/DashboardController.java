package com.dashboard.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.reactive.function.client.WebClient;

@Controller
public class DashboardController {

	@Autowired
	private WebClient.Builder webClientBuilder;

	@Value("${analytics-service.url}")
	private String analyticsServiceUrl;

	@GetMapping("/dashboard")
	public String showDashboard(Model model) {
		Map<String, Integer> cityStats = webClientBuilder.build().get().uri(analyticsServiceUrl + "/api/hit/by-city")
				.retrieve().bodyToMono(new ParameterizedTypeReference<Map<String, Integer>>() {
				}).block();

		Map<String, Integer> urlStats = webClientBuilder.build().get().uri(analyticsServiceUrl + "/api/hit/by-url")
				.retrieve().bodyToMono(new ParameterizedTypeReference<Map<String, Integer>>() {
				}).block();

		model.addAttribute("cityStats", cityStats);
		model.addAttribute("urlStats", urlStats);
		return "dashboard";
	}
}
