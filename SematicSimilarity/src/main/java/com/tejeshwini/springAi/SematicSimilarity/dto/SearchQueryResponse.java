package com.tejeshwini.springAi.SematicSimilarity.dto;

import lombok.Builder;

import java.util.List;
@Builder
public record SearchQueryResponse(
        String query,
        List<ResutData> results,
        Integer totalFound,
        Long searchTimeMS

) {
}
