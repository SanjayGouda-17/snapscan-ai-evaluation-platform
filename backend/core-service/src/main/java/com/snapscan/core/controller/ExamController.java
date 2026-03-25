package com.snapscan.core.controller;

import com.snapscan.core.dto.AnswerKeyDto;
import com.snapscan.core.dto.ExamCreateDto;
import com.snapscan.core.dto.QuestionDto;
import com.snapscan.core.entity.AnswerKey;
import com.snapscan.core.entity.Exam;
import com.snapscan.core.entity.Question;
import com.snapscan.core.service.ExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/core/exams")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;

    @PostMapping
    public ResponseEntity<Exam> createExam(@Valid @RequestBody ExamCreateDto dto) {
        return new ResponseEntity<>(examService.createExam(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Exam>> getExams(@RequestParam UUID institutionId) {
        return ResponseEntity.ok(examService.getExamsByInstitution(institutionId));
    }

    @PostMapping("/questions")
    public ResponseEntity<Question> addQuestion(@Valid @RequestBody QuestionDto dto) {
        return new ResponseEntity<>(examService.addQuestion(dto), HttpStatus.CREATED);
    }

    @PostMapping("/answer-keys")
    public ResponseEntity<AnswerKey> addAnswerKey(@Valid @RequestBody AnswerKeyDto dto) {
        return new ResponseEntity<>(examService.addAnswerKey(dto), HttpStatus.CREATED);
    }
}
