package com.example.rag_model.dto.jobs.jooblejobs;

public record JoobleJobDTO(
        String id,
        String title,
        String location,
        String snippet,
        String source,
        String type,
        String link,
        String company
) {}