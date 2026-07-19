package com.tejeshwini.springAi.SematicSimilarity.dto;

import lombok.Builder;

import java.util.List;
@Builder
public record ResutData(
        String question,
        String answer,
        List<String> tags,
        Double simlarityScore,
        Integer votes

) {
}
