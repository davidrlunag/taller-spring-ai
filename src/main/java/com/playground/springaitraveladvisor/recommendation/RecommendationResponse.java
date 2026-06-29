package com.playground.springaitraveladvisor.recommendation;

import com.playground.springaitraveladvisor.reports.PlaceReport;

public record RecommendationResponse(
		String provider,
		String placeId,
		String placeName,
		String recommendation,
		PlaceReport sourceReport) {
}
