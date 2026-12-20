package com.example.rag_model.dto.jobs;

import java.util.List;

public record JobPostingDTO(

        String jobTitle,

        String company,

        String location,

        String employmentType,

        String experienceRequired,

        List<String> requiredSkills,

        List<String> preferredSkills,

        List<String> responsibilities,

        List<String> qualifications,

        String jobDescription,

        String source,

        String sourceUrl

) {}