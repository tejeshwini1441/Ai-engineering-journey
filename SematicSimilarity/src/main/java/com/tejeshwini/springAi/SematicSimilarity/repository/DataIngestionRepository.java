package com.tejeshwini.springAi.SematicSimilarity.repository;

import com.tejeshwini.springAi.SematicSimilarity.entity.StackOverflowQA;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataIngestionRepository extends JpaRepository<StackOverflowQA, Long> {
}
