package com.eazybytes.openai.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MultiModelChatController {

  private final ChatClient anthropicChatClient;
  private final ChatClient ollamaChatClient;
  private final ChatClient sonnetChatClient;

  @GetMapping("/anthropic/chat")
  public String anthropicChat(@RequestParam("message") String message) {
    return anthropicChatClient.prompt(message).call().content();
  }

  @GetMapping("/ollama/chat")
  public String ollamaChat(@RequestParam("message") String message) {
    return ollamaChatClient.prompt(message).call().content();
  }
}
