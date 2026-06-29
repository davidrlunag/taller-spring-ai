package com.playground.springaitraveladvisor.api;

import com.playground.springaitraveladvisor.reports.PlaceReport;
import com.playground.springaitraveladvisor.reports.PlaceReport.RatingBreakdown;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/mock-api/places")
public class MockPlaceReportController {

	private static final Map<String, PlaceReport> REPORTS = Map.of(
			"poas-volcano", new PlaceReport(
					"poas-volcano",
					"Volcan Poas",
					"Costa Rica",
					"national-park",
					new RatingBreakdown(4.6, 4.2, 3.7, 4.8),
					List.of("crater views", "cloud forest", "short trails", "visitor center"),
					List.of("weather changes quickly", "parking reservation required", "sulfur smell can be strong"),
					82,
					"2026-06-20"),
			"old-san-juan", new PlaceReport(
					"old-san-juan",
					"Old San Juan",
					"Puerto Rico",
					"historic-district",
					new RatingBreakdown(4.8, 4.5, 4.0, 4.7),
					List.of("walkable streets", "forts", "food", "architecture"),
					List.of("hot afternoons", "limited parking", "can feel crowded near cruise arrivals"),
					91,
					"2026-06-18"),
			"generic-mall", new PlaceReport(
					"generic-mall",
					"Metro Center Mall",
					"Example City",
					"shopping",
					new RatingBreakdown(3.1, 3.8, 2.9, 2.7),
					List.of("air conditioning", "food court", "easy parking"),
					List.of("few unique stores", "dated facilities", "better options nearby"),
					48,
					"2026-06-15"));

	@GetMapping("/{placeId}/report")
	PlaceReport report(@PathVariable String placeId) {
		PlaceReport report = REPORTS.get(placeId);
		if (report == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown place: " + placeId);
		}
		return report;
	}
}
