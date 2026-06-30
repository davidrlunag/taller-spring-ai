package com.playground.springaitraveladvisor.api;

import com.playground.springaitraveladvisor.chat.BasicChatRequest;
import com.playground.springaitraveladvisor.chat.BasicChatResponse;
import com.playground.springaitraveladvisor.chat.BasicChatService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

	private final BasicChatService basicChatService;

	public ChatController(BasicChatService basicChatService) {
		this.basicChatService = basicChatService;
	}

	@PostMapping
	BasicChatResponse ask(@Valid @RequestBody BasicChatRequest request) {
		return basicChatService.ask(request);
	}
}
