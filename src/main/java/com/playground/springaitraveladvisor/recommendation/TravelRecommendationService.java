package com.playground.springaitraveladvisor.recommendation;

import java.time.Duration;
import java.util.List;

import com.playground.springaitraveladvisor.reports.PlaceReport;
import com.playground.springaitraveladvisor.reports.PlaceReportClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
public class TravelRecommendationService {

	private final ChatClient chatClient;
	private final ObjectMapper objectMapper;
	private final PlaceReportClient placeReportClient;

	public TravelRecommendationService(
			ChatClient.Builder chatClientBuilder,
			ObjectMapper objectMapper,
			PlaceReportClient placeReportClient) {
		this.chatClient = chatClientBuilder
				.defaultSystem("""
						Eres un asesor de viajes honesto para estudiantes de programacion.
						Responde en espanol claro. Usa solo el reporte recibido desde el API.
						Di si vale la pena visitar el sitio, para que tipo de persona aplica,
						y menciona una razon para evitarlo si el reporte lo justifica.
						""")
				.build();
		this.objectMapper = objectMapper;
		this.placeReportClient = placeReportClient;
	}

	public RecommendationResponse recommend(RecommendationRequest request) {
		PlaceReport report = placeReportClient.fetchReport(request.placeId());
		String travelerProfile = request.travelerProfile() == null || request.travelerProfile().isBlank()
				? "viajero general"
				: request.travelerProfile();

		List<String> chunks = chatClient.prompt()
				.user(userSpec -> userSpec
						.text("""
								Perfil del viajero:
								{travelerProfile}

								Reporte JSON recibido desde el API:
								{report}

								Entrega una recomendacion breve con este formato:
								- Veredicto:
								- Por que:
								- Mejor para:
								- Precaucion:
								""")
						.param("travelerProfile", travelerProfile)
						.param("report", toJson(report)))
				.stream()
				.content()
				.collectList()
				.block(Duration.ofSeconds(60));
		String recommendation = chunks == null ? "" : String.join("", chunks);

		return new RecommendationResponse(
				"anthropic",
				report.placeId(),
				report.name(),
				recommendation,
				report);
	}

	private String toJson(PlaceReport report) {
		try {
			return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(report);
		}
		catch (JacksonException exception) {
			throw new IllegalStateException("Could not serialize report for AI prompt", exception);
		}
	}
}
