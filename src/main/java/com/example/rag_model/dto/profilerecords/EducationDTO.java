package com.example.rag_model.dto.profilerecords;

public record EducationDTO(
        String institution,
        String degree,
        String fieldOfStudy,
        String graduationYear
) {}