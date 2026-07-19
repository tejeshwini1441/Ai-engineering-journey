package com.tejeshwini.springAi.SematicSimilarity.dto;

import lombok.Builder;

@Builder
public record SearchQueryRequest(
        String query,
        Integer topK,
        Double threshold

) {
}
