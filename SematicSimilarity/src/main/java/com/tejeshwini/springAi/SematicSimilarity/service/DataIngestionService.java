package com.tejeshwini.springAi.SematicSimilarity.service;

import org.springframework.ai.vectorstore.VectorStore;
import com.tejeshwini.springAi.SematicSimilarity.dto.DataFormat;
import com.tejeshwini.springAi.SematicSimilarity.dto.DataIngestionRequest;
import com.tejeshwini.springAi.SematicSimilarity.dto.DataIngestionResponse;
import com.tejeshwini.springAi.SematicSimilarity.entity.StackOverflowQA;
import com.tejeshwini.springAi.SematicSimilarity.repository.DataIngestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DataIngestionService {
    private final DataIngestionRepository dataIngestionRepository;
    private final VectorStore vectorStore;
    List<StackOverflowQA> ans=new ArrayList<>();

    public DataIngestionResponse insertData(DataIngestionRequest request) {
        for(DataFormat d:request.data()){
            StackOverflowQA data=StackOverflowQA.builder()
                    .votes(d.votes())
                    .answer(d.answer())
                    .question(d.question())
                    .tags(d.tags())
                    .build();
            ans.add(data);
        }

        List<StackOverflowQA> saved=dataIngestionRepository.saveAll(ans);

        List<Document> documents = saved.stream()
                .map(qa -> new Document(
                        qa.getQuestion() + "\n\n" + qa.getAnswer(),
                        Map.of(
                                "qaId", qa.getId(),
                                "votes", qa.getVotes(),
                                "tags", String.join(",", qa.getTags())
                        )
                ))
                .toList();

        vectorStore.add(documents);


        return DataIngestionResponse.builder()
                .count(ans.size())
                .build();
    }
}
