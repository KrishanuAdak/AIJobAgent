package com.example.rag_model.configuration.chatmemoryconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;

@Configuration 
public class ChatMemoryConfig {
    
    @Bean 
    public ChatMemoryStore chatMemoryStore(){
        return new InMemoryChatMemoryStore();
    }

}
