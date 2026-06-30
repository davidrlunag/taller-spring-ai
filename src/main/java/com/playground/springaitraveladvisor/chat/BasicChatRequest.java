package com.playground.springaitraveladvisor.chat;

import jakarta.validation.constraints.NotBlank;

public record BasicChatRequest(
		@NotBlank String question) {
}
