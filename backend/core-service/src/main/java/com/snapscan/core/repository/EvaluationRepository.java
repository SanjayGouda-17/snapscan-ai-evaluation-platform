package com.snapscan.core.repository;

import com.snapscan.core.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EvaluationRepository extends JpaRepository<Evaluation, UUID> {
    List<Evaluation> findBySubmissionId(UUID submissionId);
    List<Evaluation> findByQuestionId(UUID questionId);
}
