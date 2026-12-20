package com.example.rag_model.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.example.rag_model.dto.profilerecords.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "professional_profiles")
public class ProfessionalProfile {

    @Id
    private String id;

    private String userId;

    private PersonalDetailsDTO personalDetails;

    private List<String> technicalSkills;

    private List<WorkExperienceDTO> workExperience;

    private List<EducationDTO> education;

    private List<ProjectDTO> projects;

    private List<String> certifications;

    private List<String> achievements;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}