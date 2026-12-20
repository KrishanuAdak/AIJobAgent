package com.example.rag_model.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.rag_model.entity.JobPosting;

public interface JobPostingRepo extends MongoRepository<JobPosting, String> {

}
