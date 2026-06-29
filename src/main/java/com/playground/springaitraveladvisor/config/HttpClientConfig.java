package com.playground.springaitraveladvisor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class HttpClientConfig {

	@Bean
	RestClient reportsRestClient(RestClient.Builder builder, ReportsApiProperties properties) {
		return builder
				.baseUrl(properties.baseUrl())
				.defaultHeader("Accept", "application/json")
				.build();
	}
}
