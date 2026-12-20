package com.example.rag_model.mapper;




import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.example.rag_model.dto.jobs.JobPostingDTO;
import com.example.rag_model.entity.JobPosting;

@Component
public class JobPostingMapper {

    public JobPosting toEntity(
            JobPostingDTO dto,
            String originalDescription,
            String source,
            String sourceUrl) {

        JobPosting job = new JobPosting();

        job.setJobTitle(dto.jobTitle());
        job.setCompany(dto.company());
        job.setLocation(dto.location());
        job.setEmploymentType(dto.employmentType());
        job.setExperienceRequired(dto.experienceRequired());

        job.setRequiredSkills(dto.requiredSkills());
        job.setPreferredSkills(dto.preferredSkills());
        job.setResponsibilities(dto.responsibilities());
        job.setQualifications(dto.qualifications());

        job.setJobDescription(originalDescription);

        // Source metadata comes from the request, not the LLM.
        job.setSource(source);
        job.setSourceUrl(sourceUrl);

        LocalDateTime now = LocalDateTime.now();

        job.setCreatedAt(now);
        job.setUpdatedAt(now);

        return job;
    }
}


