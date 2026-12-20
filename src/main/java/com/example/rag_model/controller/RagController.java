package com.example.rag_model.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.rag_model.chat_service.ChatService;
import com.example.rag_model.chat_service.JobPostingService;
import com.example.rag_model.chat_service.ProfessionalProfileService;
import com.example.rag_model.dto.jobs.JobDescriptionRequest;
import com.example.rag_model.dto.profilerecords.ProfessionalProfileDTO;
import com.example.rag_model.entity.JobPosting;
import com.example.rag_model.entity.ProfessionalProfile;
import com.example.rag_model.ingestion.DocumentExtractionService;
import com.example.rag_model.profilesearch.ProfileSearchService;

@RestController
public class RagController {
    private final JobPostingService jobPostingService;
    private final ChatService chatService;
    private final DocumentExtractionService documentExtractionService;
    private final ProfessionalProfileService professionalProfileService;
    private final ProfileSearchService profileSearchService;

    public RagController(JobPostingService jobPostingService, ChatService chatService, DocumentExtractionService documentExtractionService,
            ProfessionalProfileService professionalProfileService, ProfileSearchService profileSearchService) {
        this.chatService = chatService;
        this.jobPostingService = jobPostingService;
        this.documentExtractionService = documentExtractionService;
        this.professionalProfileService = professionalProfileService;
        this.profileSearchService = profileSearchService;
    }

    @GetMapping("/api/rag")
    public String getRagData() {
        return "RAG Tested!";
    }

    @PostMapping("/chat")
    public ResponseEntity<?> sendMessage(@RequestParam String text) {
        String response = chatService.chatWithLLM(text);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/uploadResume", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file,
            @RequestParam("userId") String userId) {

        try {
            String resumeText = documentExtractionService.extractText(file);
            ProfessionalProfileDTO profile = chatService.generateResponse(resumeText);
            // ProfessionalProfile savedProfile =
            // professionalProfileService.saveOrUpdate(userId, profile);
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping("/profile/confirm")
    public ResponseEntity<?> confirmProfile(
            @RequestParam String userId,
            @RequestBody ProfessionalProfileDTO profile) {
        try {
            ProfessionalProfile savedProfile = professionalProfileService.saveOrUpdate(userId, profile);

            return ResponseEntity.ok(savedProfile);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Failed to save professional profile.");
        }
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<?> getProfile(
            @PathVariable String userId) {

        return professionalProfileService
                .getProfile(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/profile/{userId}")
    public ResponseEntity<?> updateProfile(
            @PathVariable String userId,
            @RequestBody ProfessionalProfileDTO profileDTO) {

        try {
            ProfessionalProfile updatedProfile = professionalProfileService.updateProfile(
                    userId, profileDTO);

            return ResponseEntity.ok(updatedProfile);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/profile/{userId}")
    public ResponseEntity<?> deleteProfile(
            @PathVariable String userId) {

        try {
            professionalProfileService.deleteProfile(userId);

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/profiles/search")
public ResponseEntity<List<ProfessionalProfile>> searchProfiles(

        @RequestParam(required = false) String location,

        @RequestParam(required = false) List<String> skills,

        @RequestParam(required = false) String company) {

    List<ProfessionalProfile> profiles =
            profileSearchService.searchProfiles(
                    location, skills, company
            );

    return ResponseEntity.ok(profiles);
}

@PostMapping(
    value = "/jobs/extract",
    consumes = MediaType.APPLICATION_JSON_VALUE
)
public ResponseEntity<?> extractJobDescription(
        @RequestBody JobDescriptionRequest request) {

    try {

        JobPosting savedJob = jobPostingService.extractAndSave(
                request.jobDescription(),
                request.source(),
                request.sourceUrl()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedJob);

    } catch (IllegalArgumentException e) {

        return ResponseEntity.badRequest()
                .body(e.getMessage());

    } catch (Exception e) {

        return ResponseEntity.internalServerError()
                .body("Failed to process job description.");
    }
}

}
