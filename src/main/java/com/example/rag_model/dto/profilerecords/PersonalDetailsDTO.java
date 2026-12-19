package com.example.rag_model.dto.profilerecords;

public record PersonalDetailsDTO(
        String fullName,
        String email,
        String phone,
        String location
) {}