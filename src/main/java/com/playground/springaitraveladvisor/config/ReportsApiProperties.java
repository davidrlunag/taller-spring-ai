package com.playground.springaitraveladvisor.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "travel.reports-api")
public record ReportsApiProperties(String baseUrl) {
}
