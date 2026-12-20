package com.example.rag_model.chat_service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.rag_model.dto.profilerecords.ProfessionalProfileDTO;
import com.example.rag_model.entity.ProfessionalProfile;
import com.example.rag_model.repo.ProfessionalProfileRepo;

@Service
public class ProfessionalProfileService {

    private final ProfessionalProfileRepo repository;
    private final ProfessionalProfileMapper mapper;

    public ProfessionalProfileService(
            ProfessionalProfileRepo repository,
            ProfessionalProfileMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    public ProfessionalProfile saveOrUpdate(
            String userId,
            ProfessionalProfileDTO dto) {

        LocalDateTime now = LocalDateTime.now();

        // Check whether the user already has a profile
        ProfessionalProfile profile = repository
                .findByUserId(userId)
                .orElseGet(ProfessionalProfile::new);

        boolean isNewProfile = profile.getId() == null;

        // Map newly extracted resume information
        ProfessionalProfile updatedProfile = mapper.toEntity(dto);

        // Preserve existing MongoDB ID
        updatedProfile.setId(profile.getId());

        // Associate profile with user
        updatedProfile.setUserId(userId);

        // Maintain creation timestamp
        updatedProfile.setCreatedAt(
                isNewProfile ? now : profile.getCreatedAt());

        // Update modification timestamp
        updatedProfile.setUpdatedAt(now);

        return repository.save(updatedProfile);
    }

    // Retrieve candidate profile
    public Optional<ProfessionalProfile> getProfile(String userId) {
        return repository.findByUserId(userId);
    }

    // Update existing candidate profile
    public ProfessionalProfile updateProfile(
            String userId,
            ProfessionalProfileDTO dto) {

        ProfessionalProfile existingProfile = repository
                .findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Candidate profile not found"));

        // Convert updated DTO into entity
        ProfessionalProfile updatedProfile = mapper.toEntity(dto);

        // Preserve existing database information
        updatedProfile.setId(existingProfile.getId());
        updatedProfile.setUserId(existingProfile.getUserId());
        updatedProfile.setCreatedAt(existingProfile.getCreatedAt());

        // Update modification timestamp
        updatedProfile.setUpdatedAt(LocalDateTime.now());

        return repository.save(updatedProfile);
    }

    // Delete candidate profile
    public void deleteProfile(String userId) {

        ProfessionalProfile profile = repository
                .findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Candidate profile not found"));

        repository.delete(profile);
    }
}
