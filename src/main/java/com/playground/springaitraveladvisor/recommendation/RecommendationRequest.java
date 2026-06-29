package com.playground.springaitraveladvisor.recommendation;

import jakarta.validation.constraints.NotBlank;

public record RecommendationRequest(
		@NotBlank String placeId,
		String travelerProfile) {
}
