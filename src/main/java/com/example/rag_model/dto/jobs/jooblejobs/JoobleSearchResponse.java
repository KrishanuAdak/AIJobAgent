package com.example.rag_model.dto.jobs.jooblejobs;

import java.util.List;

public record JoobleSearchResponse(
        Integer totalCount,
        List<JoobleJobDTO> jobs
) {}