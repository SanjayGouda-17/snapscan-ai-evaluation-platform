package com.snapscan.core.controller;

import com.snapscan.core.dto.SubmissionCreateDto;
import com.snapscan.core.entity.Evaluation;
import com.snapscan.core.entity.EvaluationJob;
import com.snapscan.core.entity.Submission;
import com.snapscan.core.service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/core/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public ResponseEntity<Submission> registerSubmission(@Valid @RequestBody SubmissionCreateDto dto) {
        return new ResponseEntity<>(submissionService.registerSubmission(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Submission>> getSubmissions(@RequestParam UUID examId) {
        return ResponseEntity.ok(submissionService.getSubmissionsByExam(examId));
    }

    @PostMapping("/{id}/evaluate")
    public ResponseEntity<EvaluationJob> triggerEvaluation(@PathVariable UUID id) {
        return ResponseEntity.ok(submissionService.triggerEvaluation(id));
    }

    @GetMapping("/{id}/evaluations")
    public ResponseEntity<List<Evaluation>> getEvaluationResults(@PathVariable UUID id) {
        return ResponseEntity.ok(submissionService.getEvaluationResults(id));
    }
}
