package com.playground.springaitraveladvisor.chat;

public record ModelRoute(
		String selectedProvider,
		QuestionDifficulty difficulty,
		String reason) {
}
