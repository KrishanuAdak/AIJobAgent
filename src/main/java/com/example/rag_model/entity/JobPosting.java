package com.example.rag_model.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "job_postings")
public class JobPosting {

    @Id
    private String id;

    private String jobTitle;

    private String company;

    private String location;

    private String employmentType;

    private String experienceRequired;

    private List<String> requiredSkills;

    private List<String> preferredSkills;

    private List<String> responsibilities;

    private List<String> qualifications;

    private String jobDescription;

    private String source;

    private String sourceUrl;

    private LocalDateTime postedAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    
}
