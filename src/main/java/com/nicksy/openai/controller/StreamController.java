package com.nicksy.openai.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class StreamController {
    private final ChatClient ollamaChatClient;

    @GetMapping("stream")
    public Flux<String> stream(@RequestParam String message) {
        return ollamaChatClient.prompt().user(message).stream().content();
    }
}
