package com.example.rag_model.dto.profilerecords;

import java.util.List;
public record ProfessionalProfileDTO(
        PersonalDetailsDTO personalDetails,
        List<String> technicalSkills,
        List<WorkExperienceDTO> workExperience,
        List<EducationDTO> education,
        List<ProjectDTO> projects,
        List<String> certifications,
        List<String> achievements
) {}
