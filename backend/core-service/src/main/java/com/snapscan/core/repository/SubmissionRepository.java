package com.snapscan.core.repository;

import com.snapscan.core.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, UUID> {
    List<Submission> findByExamId(UUID examId);
    List<Submission> findByStudentId(UUID studentId);
}
