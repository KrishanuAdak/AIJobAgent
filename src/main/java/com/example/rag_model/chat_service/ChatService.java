package com.example.rag_model.chat_service;

import org.springframework.stereotype.Service;

import com.example.rag_model.SystemMessage.ProfileExtractionAssistant;
import com.example.rag_model.dto.profilerecords.ProfessionalProfileDTO;

import dev.langchain4j.model.chat.ChatModel;

@Service 
public class ChatService {
    private final ChatModel chatModel;
    private final ProfileExtractionAssistant assistant;

    public ChatService(ChatModel chatModel, ProfileExtractionAssistant assistant) {
        this.chatModel = chatModel;
        this.assistant = assistant;
    }
    public String chatWithLLM(String userMessage) {
        if(userMessage==null || userMessage.isEmpty()){
            throw new IllegalArgumentException("User message cannot be null or empty");
        }
        return chatModel.chat(userMessage);
    }
    public ProfessionalProfileDTO generateResponse(String resumeText) {
    
        //String response=chatModel.chat(userMessage);
        // String response=assistant.extractProfile(userMessage);
        if(resumeText==null || resumeText.isEmpty()){
            throw new IllegalArgumentException("Resume text cannot be null or empty");
        }//
        return assistant.extractProfile(resumeText);
    }

}
