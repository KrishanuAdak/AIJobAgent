package com.example.rag_model.profilesearch;
import java.util.List;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import com.example.rag_model.entity.ProfessionalProfile;

@Service
public class ProfileSearchService {

    private final MongoTemplate mongoTemplate;

    public ProfileSearchService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public List<ProfessionalProfile> searchProfiles(
            String location,
            List<String> skills,
            String company) {

        Query query = new Query();

        // Filter by location
        if (location != null && !location.isBlank()) {
            query.addCriteria(
                Criteria.where("personalDetails.location")
                        .regex("^" + java.util.regex.Pattern.quote(location) + "$", "i")
            );
        }

        // Filter by technical skills
        if (skills != null && !skills.isEmpty()) {
            query.addCriteria(
                Criteria.where("technicalSkills").all(skills)
            );
        }

        // Filter by company
        if (company != null && !company.isBlank()) {
            query.addCriteria(
                Criteria.where("workExperience.company")
                        .regex("^" + java.util.regex.Pattern.quote(company) + "$", "i")
            );
        }

        return mongoTemplate.find(query, ProfessionalProfile.class);
    }
}