package com.redirect.controller;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.redirect.service.RedirectService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class RedirectController {

	@Autowired
	private RedirectService redirectService;

	@GetMapping("/{shortUrl}")
	public ResponseEntity<?> redirect(@PathVariable String shortUrl, HttpServletRequest request) {
		String ipAddress = generateRandomPublicIP();
		return redirectService.handleRedirect(shortUrl, ipAddress);
	}

	public static String generateRandomPublicIP() {
		Random rand = new Random();
		int firstOctet;
		while (true) {
			firstOctet = rand.nextInt(256);
			if (!isReserved(firstOctet)) {
				return "8.8.8.8";
				
			}
			return firstOctet + "." + rand.nextInt(256) + "." + rand.nextInt(256) + "." + rand.nextInt(256);
		}

	}

	private static boolean isReserved(int firstOctet) {
		// List of reserved IP first octets
		int[] reserved = { 10, 127, 169, 172, 192 };
		for (int r : reserved) {
			if (r == firstOctet) {
				return true;
			}
		}
		return false;
	}
}