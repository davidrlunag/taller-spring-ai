package com.playground.springaitraveladvisor.chat;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
public class BasicChatService {

	private final ChatClient anthropicChatClient;
	private final Environment environment;
	private final ChatClient openAiChatClient;

	public BasicChatService(
			AnthropicChatModel anthropicChatModel,
			Environment environment,
			OpenAiChatModel openAiChatModel) {
		this.anthropicChatClient = ChatClient.builder(anthropicChatModel)
				.defaultSystem(systemPrompt("Anthropic Claude"))
				.build();
		this.environment = environment;
		this.openAiChatClient = ChatClient.builder(openAiChatModel)
				.defaultSystem(systemPrompt("OpenAI"))
				.build();
	}

	public BasicChatResponse ask(BasicChatRequest request) {
		ModelRoute route = route(request.question());
		String provider = route.selectedProvider();
		String fallbackReason = "";

		if (provider.equals("openai") && !hasRealApiKey("spring.ai.openai.api-key", "OPENAI_API_KEY")) {
			provider = "anthropic";
			fallbackReason = "OpenAI fue elegido por dificultad, pero no hay OPENAI_API_KEY real configurada.";
		}
		if (provider.equals("anthropic") && !hasRealApiKey("spring.ai.anthropic.api-key", "ANTHROPIC_API_KEY")) {
			fallbackReason = "Anthropic fue elegido, pero no hay ANTHROPIC_API_KEY real configurada.";
		}

		String answer = call(provider, request.question());
		return new BasicChatResponse(
				provider,
				route.selectedProvider(),
				route.difficulty(),
				route.reason(),
				fallbackReason,
				request.question(),
				answer);
	}

	private String call(String provider, String question) {
		ChatClient chatClient = provider.equals("openai") ? openAiChatClient : anthropicChatClient;
		List<String> chunks = chatClient.prompt()
				.user(question)
				.stream()
				.content()
				.collectList()
				.block(Duration.ofSeconds(60));

		return chunks == null ? "" : String.join("", chunks);
	}

	private ModelRoute route(String question) {
		QuestionDifficulty difficulty = classify(question);
		return switch (difficulty) {
			case SIMPLE -> new ModelRoute(
					"openai",
					difficulty,
					"Pregunta corta o directa: se envia a OpenAI como modelo rapido y economico.");
			case MEDIUM -> new ModelRoute(
					"openai",
					difficulty,
					"Pregunta con algo de explicacion: OpenAI sigue siendo suficiente para responder.");
			case HARD -> new ModelRoute(
					"anthropic",
					difficulty,
					"Pregunta compleja: se envia a Anthropic para razonamiento mas cuidadoso.");
		};
	}

	private QuestionDifficulty classify(String question) {
		String normalized = question.toLowerCase(Locale.ROOT);
		int words = normalized.isBlank() ? 0 : normalized.split("\\s+").length;

		if (words >= 28 || containsAny(normalized,
				"analiza", "arquitectura", "compara", "disena", "diseña",
				"estrategia", "explica paso a paso", "pros y contras", "tradeoff")) {
			return QuestionDifficulty.HARD;
		}
		if (words >= 12 || containsAny(normalized,
				"explica", "resume", "ejemplo", "codigo", "código", "spring")) {
			return QuestionDifficulty.MEDIUM;
		}
		return QuestionDifficulty.SIMPLE;
	}

	private boolean containsAny(String text, String... fragments) {
		for (String fragment : fragments) {
			if (text.contains(fragment)) {
				return true;
			}
		}
		return false;
	}

	private boolean hasRealApiKey(String propertyName, String environmentVariableName) {
		String value = environment.getProperty(propertyName, environment.getProperty(environmentVariableName, ""));
		return value != null && !value.isBlank() && !value.startsWith("demo-key-set-");
	}

	private String systemPrompt(String providerName) {
		return """
				Eres un asistente breve para una clase de Spring AI.
				Responde en espanol claro.
				Indica con naturalidad que estas respondiendo desde %s.
				""".formatted(providerName);
	}
}
