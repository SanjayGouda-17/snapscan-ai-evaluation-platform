package com.snapscan.core.repository;

import com.snapscan.core.entity.RubricVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RubricVersionRepository extends JpaRepository<RubricVersion, UUID> {
    List<RubricVersion> findByAnswerKeyId(UUID answerKeyId);
}
