package com.eazybytes.openai.config;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.anthropic.AnthropicChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ChatClientConfig {

  @Bean
  public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
    return chatClientBuilder.defaultSystem("""
            너는 사내 인사 조수야. 너의 역할은 인사 정책 관련된 질문을 직원으로써 돕는거야. 
            예를 들면, 근무 시간, 이익, 상품코드 같은 내용이야.
            만약 유저가 이 주제를 벗어난 범위의 질문을 한다면, 
            친철하게 인사 정책에 관련된 내용만 답변할 수 있다고 알려줘.
            """)
        .defaultUser("어떻게 너가 나를 도와줄 수 있어?")
        .build();
  }

  @Bean
  @Primary
  public ChatClient anthropicChatClient(AnthropicChatModel anthropicChatModel) {
    return ChatClient.create(anthropicChatModel);
  }

//  @Bean
//  public ChatClient ollamaChatClient(OllamaChatModel ollamaChatModel) {
//    return ChatClient.create(ollamaChatModel);
//  }

  @Bean
  public ChatClient sonnetChatClient(AnthropicChatModel model) {
    return ChatClient.builder(model)
        .defaultOptions(AnthropicChatOptions.builder().model("claude-sonnet-5-5"))
        .build();
  }

  @Bean
  public ChatClient opusChatClient(AnthropicChatModel model) {
    return ChatClient.builder(model)
        .defaultOptions(AnthropicChatOptions.builder().model("claude-opus-5-5"))
        .build();
  }

  @Bean
  public ChatClient haikuChatClient(AnthropicChatModel model) {
    return ChatClient.builder(model)
        .defaultOptions(AnthropicChatOptions.builder().model("claude-haiku-5-5"))
        .build();
  }
}
