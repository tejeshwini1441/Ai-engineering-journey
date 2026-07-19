package com.tejeshwini.springAi.SematicSimilarity.controller;

import com.tejeshwini.springAi.SematicSimilarity.dto.DataIngestionRequest;
import com.tejeshwini.springAi.SematicSimilarity.dto.DataIngestionResponse;
import com.tejeshwini.springAi.SematicSimilarity.service.DataIngestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DataIngestionController {

    private final DataIngestionService dataIngestionService;

    @PostMapping("/api/data/ingestion")
    public ResponseEntity<DataIngestionResponse> ingestiondata(@RequestBody DataIngestionRequest request){
        long startTime = System.currentTimeMillis();

        DataIngestionResponse response = dataIngestionService.insertData(request);

        long endTime = System.currentTimeMillis();

        double timeTaken = (endTime - startTime) / 1000.0;
        response.setTime(timeTaken);

        return ResponseEntity.ok(response);
    }
}
