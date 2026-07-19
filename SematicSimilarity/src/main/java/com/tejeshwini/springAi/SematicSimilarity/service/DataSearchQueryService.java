package com.tejeshwini.springAi.SematicSimilarity.service;

import com.tejeshwini.springAi.SematicSimilarity.dto.ResutData;
import com.tejeshwini.springAi.SematicSimilarity.dto.SearchQueryRequest;
import com.tejeshwini.springAi.SematicSimilarity.dto.SearchQueryResponse;
import com.tejeshwini.springAi.SematicSimilarity.entity.StackOverflowQA;
import com.tejeshwini.springAi.SematicSimilarity.repository.DataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DataSearchQueryService {
    private final VectorStore vectorStore;
    private final DataRepository dataRepository;

    public SearchQueryResponse searchdata(SearchQueryRequest request) {
        Long start=System.nanoTime();

        SearchRequest request1 = SearchRequest.builder()
                .query(request.query())
                .topK(request.topK())
                .similarityThreshold(request.threshold())
                .build();



        List<Document> documents= vectorStore.similaritySearch(request1);
        List<ResutData> results=new ArrayList<>();
        for(Document document:documents){
            Long id = ((Number) document.getMetadata().get("qaId")).longValue();

            StackOverflowQA stackOverflowQA = dataRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("QA not found with id: " + id));
            ResutData result= ResutData.builder()
                    .question(stackOverflowQA.getQuestion())
                    .answer(stackOverflowQA.getAnswer())
                    .votes(stackOverflowQA.getVotes())
                    .tags(stackOverflowQA.getTags())
                    .simlarityScore(document.getScore())
                    .build();
            results.add(result);
        }

        double search = (System.nanoTime() - start) / 1_000_000.0;
        log.info("doc- created " );
        return SearchQueryResponse.builder()
                .query(request.query())
                .results(results)
                .totalFound(results.size())
                .searchTimeMS((long) search)
                .build();
    }
}
