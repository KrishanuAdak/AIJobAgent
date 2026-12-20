package com.example.rag_model.chat_service;

import org.springframework.stereotype.Service;

import com.example.rag_model.SystemMessage.JobDescriptionExtractionAssistant;
import com.example.rag_model.dto.jobs.JobPostingDTO;
import com.example.rag_model.entity.JobPosting;
import com.example.rag_model.mapper.JobPostingMapper;
import com.example.rag_model.repo.JobPostingRepo;

@Service
public class JobPostingService {
    private final JobDescriptionExtractionAssistant assistant;
    private final JobPostingMapper mapper;
    private final JobPostingRepo repository;
    public JobPostingService(
            JobDescriptionExtractionAssistant assistant,
            JobPostingMapper mapper,
            JobPostingRepo repository) {

        this.assistant = assistant;
        this.mapper = mapper;
        this.repository = repository;
    }

    public JobPosting extractAndSave(
            String description,
            String source,
            String sourceUrl) {

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                    "Job description cannot be empty");
        }

        // Step 1: Extract structured information
        JobPostingDTO dto = assistant.extractJobDetails(description);

        if (dto == null || dto.jobTitle() == null
                || dto.jobTitle().isBlank()) {
            throw new IllegalArgumentException(
                    "Could not extract a valid job title");
        }

        // Step 2: Convert DTO to MongoDB entity
        JobPosting job = mapper.toEntity(
                dto, description, source, sourceUrl);

        // Step 3: Save in MongoDB
        return repository.save(job);
    }
}
