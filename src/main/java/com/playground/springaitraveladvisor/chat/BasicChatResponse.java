package com.playground.springaitraveladvisor.chat;

public record BasicChatResponse(
		String provider,
		String question,
		String answer) {
}
