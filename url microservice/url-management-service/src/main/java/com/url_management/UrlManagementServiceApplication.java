package com.url_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class UrlManagementServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UrlManagementServiceApplication.class, args);
	}

}
