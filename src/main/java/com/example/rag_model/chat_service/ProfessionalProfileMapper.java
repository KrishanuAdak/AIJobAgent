package com.example.rag_model.chat_service;

import org.springframework.stereotype.Component;

import com.example.rag_model.dto.profilerecords.ProfessionalProfileDTO;
import com.example.rag_model.entity.ProfessionalProfile;

@Component
public class ProfessionalProfileMapper {

    public ProfessionalProfile toEntity(ProfessionalProfileDTO dto) {

        ProfessionalProfile profile = new ProfessionalProfile();

        profile.setPersonalDetails(dto.personalDetails());
        profile.setTechnicalSkills(dto.technicalSkills());
        profile.setWorkExperience(dto.workExperience());
        profile.setEducation(dto.education());
        profile.setProjects(dto.projects());
        profile.setCertifications(dto.certifications());
        profile.setAchievements(dto.achievements());

        return profile;
    }
}
