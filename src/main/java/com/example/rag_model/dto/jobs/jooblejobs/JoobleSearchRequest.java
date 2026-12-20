package com.example.rag_model.dto.jobs.jooblejobs;

import com.fasterxml.jackson.annotation.JsonProperty;

public record JoobleSearchRequest(
        String keywords,
        String location,
        Integer page,

        @JsonProperty("ResultOnPage")
        Integer resultOnPage,

        Boolean companysearch
) {}