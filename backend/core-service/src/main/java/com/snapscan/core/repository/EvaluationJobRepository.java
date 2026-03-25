package com.snapscan.core.repository;

import com.snapscan.core.entity.EvaluationJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EvaluationJobRepository extends JpaRepository<EvaluationJob, UUID> {
    Optional<EvaluationJob> findBySubmissionId(UUID submissionId);
}
