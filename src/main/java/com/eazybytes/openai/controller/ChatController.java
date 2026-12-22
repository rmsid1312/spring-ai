package com.eazybytes.openai.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
//@RequiredArgsConstructor
public class ChatController {

  private final ChatClient chatClient;

  public ChatController(ChatClient chatClient) {
    this.chatClient = chatClient;
  }


  @GetMapping("/chat")
  public String chat(@RequestParam("message") String message) {
    return chatClient
        .prompt()
        .system("당신은 IT 보안 전문가입니다.")
        .user(message)
        .call()
        .content();
  }
}
