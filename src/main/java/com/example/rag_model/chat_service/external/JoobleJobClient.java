package com.example.rag_model.chat_service.external;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.example.rag_model.dto.jobs.ExternalJobDTO;
import com.example.rag_model.dto.jobs.jooblejobs.JoobleJobDTO;
import com.example.rag_model.dto.jobs.jooblejobs.JoobleSearchRequest;
import com.example.rag_model.dto.jobs.jooblejobs .JoobleSearchResponse;

@Component
public class JoobleJobClient implements JobSourceClient {

    private final RestClient restClient;
    private final String apiKey;

    // public JoobleJobClient(
    //         RestClient.Builder builder,
    //         @Value("${jooble.api.base-url}") String baseUrl,
    //         @Value("${jooble.api.key}") String apiKey) {

    //     this.restClient = builder
    //             .baseUrl(baseUrl)
    //             .build();

    //     this.apiKey = apiKey;
    // }

    public JoobleJobClient(
        @Value("${jooble.api.base-url}") String baseUrl,
        @Value("${jooble.api.key}") String apiKey) {

    this.restClient = RestClient.builder()
            .baseUrl(baseUrl)
            .build();

    this.apiKey = apiKey;
}

    @Override
    public String sourceName() {
        return "Jooble";
    }

    @Override
    public List<ExternalJobDTO> fetchJobs(
            String keyword,
            String location,
            int page) {

        JoobleSearchResponse response = restClient.post()
                .uri("/{apiKey}", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new JoobleSearchRequest(
                        keyword,
                        location,
                        page,
                        20,
                        false
                ))
                .retrieve()
                .body(JoobleSearchResponse.class);

        if (response == null || response.jobs() == null) {
            return List.of();
        }

        List<ExternalJobDTO> jobs = new ArrayList<>();

        for (JoobleJobDTO job : response.jobs()) {

            jobs.add(new ExternalJobDTO(
                    job.id() != null ? job.id().toString() : null,
                    job.title(),
                    job.company(),
                    job.location(),
                    job.snippet(),
                    job.type(),
                    sourceName(),
                    job.link()
            ));
        }

        return jobs;
    }
}