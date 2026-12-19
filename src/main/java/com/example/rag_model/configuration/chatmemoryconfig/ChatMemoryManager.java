package com.example.rag_model.configuration.chatmemoryconfig;

import org.springframework.stereotype.Component;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;

@Component
public class ChatMemoryManager {

    private final ChatMemoryStore chatMemoryStore;
    public ChatMemoryManager(ChatMemoryStore chatMemoryStore) {
        this.chatMemoryStore = chatMemoryStore;
    }
    public ChatMemory getMemory(String conversationId) {

        return MessageWindowChatMemory.builder()
                .id(conversationId)
                .maxMessages(20)
                .chatMemoryStore(chatMemoryStore)
                .build();
    }
}