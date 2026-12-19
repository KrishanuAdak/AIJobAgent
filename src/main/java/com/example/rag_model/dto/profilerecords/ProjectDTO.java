package com.example.rag_model.dto.profilerecords;

import java.util.List;

public record ProjectDTO(
        String name,
        String description,
        List<String> technologies
) {}