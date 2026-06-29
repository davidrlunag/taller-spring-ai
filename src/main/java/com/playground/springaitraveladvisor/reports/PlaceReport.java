package com.playground.springaitraveladvisor.reports;

import java.util.List;

public record PlaceReport(
		String placeId,
		String name,
		String country,
		String category,
		RatingBreakdown ratings,
		List<String> highlights,
		List<String> warnings,
		int popularityScore,
		String reportDate) {

	public record RatingBreakdown(
			double overall,
			double value,
			double accessibility,
			double uniqueness) {
	}
}
