package com.example.rag_model.dto.jobs;

public record JobDescriptionRequest(
        String jobDescription,
        String source,
        String sourceUrl
) {}
