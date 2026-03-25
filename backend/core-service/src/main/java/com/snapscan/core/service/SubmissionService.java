package com.snapscan.core.service;

import com.snapscan.core.dto.SubmissionCreateDto;
import com.snapscan.core.entity.Evaluation;
import com.snapscan.core.entity.EvaluationJob;
import com.snapscan.core.entity.Exam;
import com.snapscan.core.entity.Submission;
import com.snapscan.core.entity.User;
import com.snapscan.core.event.SubmissionEventProducer;
import com.snapscan.core.exception.ResourceNotFoundException;
import com.snapscan.core.repository.EvaluationJobRepository;
import com.snapscan.core.repository.EvaluationRepository;
import com.snapscan.core.repository.ExamRepository;
import com.snapscan.core.repository.SubmissionRepository;
import com.snapscan.core.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final ExamRepository examRepository;
    private final UserRepository userRepository;
    private final EvaluationJobRepository evaluationJobRepository;
    private final EvaluationRepository evaluationRepository;
    private final SubmissionEventProducer eventProducer;

    @Transactional
    public Submission registerSubmission(SubmissionCreateDto dto) {
        log.info("Registering submission for exam: {} by student: {}", dto.getExamId(), dto.getStudentId());
        Exam exam = examRepository.findById(dto.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
                
        User student = userRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
                
        Submission submission = Submission.builder()
                .exam(exam)
                .student(student)
                .documentUrl(dto.getDocumentUrl())
                .status("UPLOADED")
                .build();
                
        submission = submissionRepository.save(submission);
        
        eventProducer.publishSubmissionCreated(submission.getId(), submission.getDocumentUrl());
        
        return submission;
    }
    
    @Transactional(readOnly = true)
    public List<Submission> getSubmissionsByExam(UUID examId) {
        return submissionRepository.findByExamId(examId);
    }

    @Transactional
    public EvaluationJob triggerEvaluation(UUID submissionId) {
        log.info("Triggering AI evaluation for submission: {}", submissionId);
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));
                
        if (!"UPLOADED".equals(submission.getStatus()) && !"OCR_DONE".equals(submission.getStatus())) {
            throw new IllegalStateException("Submission is not in correct state for evaluation");
        }
        
        EvaluationJob job = evaluationJobRepository.findBySubmissionId(submissionId)
                .orElseGet(() -> EvaluationJob.builder().submission(submission).build());
                
        job.setStatus("QUEUED");
        job.setStartedAt(LocalDateTime.now());
        job = evaluationJobRepository.save(job);
        
        eventProducer.publishEvaluationTriggered(submissionId);
        
        return job;
    }
    
    @Transactional(readOnly = true)
    public List<Evaluation> getEvaluationResults(UUID submissionId) {
        return evaluationRepository.findBySubmissionId(submissionId);
    }
}
