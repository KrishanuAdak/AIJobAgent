package com.example.rag_model.dto.jobs;
public record ExternalJobDTO(

        String externalId,

        String title,

        String company,

        String location,

        String description,

        String employmentType,

        String source,

        String sourceUrl

) {}