package com.playground.springaitraveladvisor.chat;

import java.time.Duration;
import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class BasicChatService {

	private final ChatClient chatClient;

	public BasicChatService(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder
				.defaultSystem("""
						Eres un asistente breve para una clase de Spring AI.
						Responde en espanol claro y confirma cuando la integracion con el LLM funciona.
						""")
				.build();
	}

	public BasicChatResponse ask(BasicChatRequest request) {
		List<String> chunks = chatClient.prompt()
				.user(request.question())
				.stream()
				.content()
				.collectList()
				.block(Duration.ofSeconds(60));

		String answer = chunks == null ? "" : String.join("", chunks);
		return new BasicChatResponse("anthropic", request.question(), answer);
	}
}
