package com.example.rag_model.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.rag_model.entity.ProfessionalProfile;

public interface ProfessionalProfileRepo extends MongoRepository<ProfessionalProfile,String>{

    Optional<ProfessionalProfile> findByUserId(String userId);

}
