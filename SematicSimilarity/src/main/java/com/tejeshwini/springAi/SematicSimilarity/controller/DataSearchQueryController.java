package com.tejeshwini.springAi.SematicSimilarity.controller;

import com.tejeshwini.springAi.SematicSimilarity.dto.SearchQueryRequest;
import com.tejeshwini.springAi.SematicSimilarity.dto.SearchQueryResponse;
import com.tejeshwini.springAi.SematicSimilarity.service.DataSearchQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class DataSearchQueryController {
    private final DataSearchQueryService dataSearchQueryService;

    @PostMapping("/api/search/query")
    public ResponseEntity<SearchQueryResponse> searchData(@RequestBody SearchQueryRequest searchQueryRequest){
        return ResponseEntity.ok(dataSearchQueryService.searchdata(searchQueryRequest));
    }
}
