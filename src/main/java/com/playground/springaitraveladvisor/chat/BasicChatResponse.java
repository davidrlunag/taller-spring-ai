package com.playground.springaitraveladvisor.chat;

public record BasicChatResponse(
		String provider,
		String selectedProvider,
		QuestionDifficulty difficulty,
		String routingReason,
		String fallbackReason,
		String question,
		String answer) {
}
