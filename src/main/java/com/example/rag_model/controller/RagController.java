package com.example.rag_model.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag_model.chat_service.ChatService;
import com.example.rag_model.dto.ChatRequest;
import com.example.rag_model.dto.profilerecords.ProfessionalProfileDTO;
import com.example.rag_model.ingestion.DocumentExtractionService;

@RestController 
public class RagController {
    private final ChatService chatService;
    private final DocumentExtractionService documentExtractionService;

    public RagController(ChatService chatService, DocumentExtractionService documentExtractionService) {
        this.chatService = chatService;
        this.documentExtractionService = documentExtractionService;
    }

    @GetMapping("/api/rag")
    public String getRagData() {
        return "RAG Tested!";
    }
    
    @PostMapping ("/chat")
    public ResponseEntity<?> sendMessage(@RequestParam String text)
    {
        String response = chatService.chatWithLLM(text);
        return ResponseEntity.ok(response);
    }
    

    @PostMapping(value="/uploadResume",consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file){
        
        try{
            String resumeText = documentExtractionService.extractText(file);
            ProfessionalProfileDTO profile = chatService.generateResponse(resumeText);
            return ResponseEntity.ok(profile);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

}
