package com.example.rag_model.chat_service.external;

import java.util.List;

import com.example.rag_model.dto.jobs.ExternalJobDTO;

public interface JobSourceClient {

    String sourceName();
    List<ExternalJobDTO> fetchJobs(String keyword,String location, int page);

}
