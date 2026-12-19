package com.example.rag_model.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

@Configuration 
public class RagConfig {
    
    @Value("${OPEN_AI_API_KEY}")
    private String openAiApiKey;

    @Bean
    public ChatModel chatLanguageModel(){
        System.out.println("OpenAI API Key: " + openAiApiKey); // Debugging line to check if the API key is being read correctly
        return OpenAiChatModel.builder()
        .modelName("gpt-4o-mini")
        .temperature(0.4)
        .maxTokens(2000)    //MaxToken is set to 2000 means max 2000 tokens can be generated for longer responses [token is small unit of text]
        .apiKey(openAiApiKey)
        .build();
    }

}
