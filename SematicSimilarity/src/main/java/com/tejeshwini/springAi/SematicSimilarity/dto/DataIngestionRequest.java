package com.tejeshwini.springAi.SematicSimilarity.dto;

import java.util.List;

public record DataIngestionRequest(
        List<DataFormat> data
) {
}
