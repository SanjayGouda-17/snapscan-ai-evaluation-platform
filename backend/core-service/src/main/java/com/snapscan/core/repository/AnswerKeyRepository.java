package com.snapscan.core.repository;

import com.snapscan.core.entity.AnswerKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AnswerKeyRepository extends JpaRepository<AnswerKey, UUID> {
    Optional<AnswerKey> findByQuestionId(UUID questionId);
}
