package com.playground.springaitraveladvisor.api;

import com.playground.springaitraveladvisor.recommendation.RecommendationRequest;
import com.playground.springaitraveladvisor.recommendation.RecommendationResponse;
import com.playground.springaitraveladvisor.recommendation.TravelRecommendationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

	private final TravelRecommendationService recommendationService;

	public RecommendationController(TravelRecommendationService recommendationService) {
		this.recommendationService = recommendationService;
	}

	@PostMapping
	RecommendationResponse recommend(@Valid @RequestBody RecommendationRequest request) {
		return recommendationService.recommend(request);
	}
}
