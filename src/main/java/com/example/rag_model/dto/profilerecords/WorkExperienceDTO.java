package com.example.rag_model.dto.profilerecords;

import java.util.List;

public record WorkExperienceDTO(
        String company,
        String designation,
        String startDate,
        String endDate,
        List<String> responsibilities
) {}