package com.snapscan.core.service;

import com.snapscan.core.dto.AnswerKeyDto;
import com.snapscan.core.dto.ExamCreateDto;
import com.snapscan.core.dto.QuestionDto;
import com.snapscan.core.entity.AnswerKey;
import com.snapscan.core.entity.Exam;
import com.snapscan.core.entity.Institution;
import com.snapscan.core.entity.Question;
import com.snapscan.core.exception.ResourceNotFoundException;
import com.snapscan.core.repository.AnswerKeyRepository;
import com.snapscan.core.repository.ExamRepository;
import com.snapscan.core.repository.InstitutionRepository;
import com.snapscan.core.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExamService {

    private final ExamRepository examRepository;
    private final InstitutionRepository institutionRepository;
    private final QuestionRepository questionRepository;
    private final AnswerKeyRepository answerKeyRepository;

    @Transactional
    public Exam createExam(ExamCreateDto dto) {
        log.info("Creating new exam: {}", dto.getName());
        Institution inst = institutionRepository.findById(dto.getInstitutionId())
                .orElseThrow(() -> new ResourceNotFoundException("Institution not found"));
                
        Exam exam = Exam.builder()
                .institution(inst)
                .name(dto.getName())
                .date(dto.getDate())
                .build();
                
        return examRepository.save(exam);
    }
    
    @Transactional(readOnly = true)
    public List<Exam> getExamsByInstitution(UUID institutionId) {
        return examRepository.findByInstitutionId(institutionId);
    }

    @Transactional
    public Question addQuestion(QuestionDto dto) {
        log.info("Adding question to exam: {}", dto.getExamId());
        Exam exam = examRepository.findById(dto.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
                
        Question question = Question.builder()
                .exam(exam)
                .content(dto.getContent())
                .maxMarks(dto.getMaxMarks())
                .build();
                
        return questionRepository.save(question);
    }

    @Transactional
    public AnswerKey addAnswerKey(AnswerKeyDto dto) {
        log.info("Adding answer key to question: {}", dto.getQuestionId());
        Question question = questionRepository.findById(dto.getQuestionId())
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
                
        AnswerKey answerKey = AnswerKey.builder()
                .question(question)
                .sampleAnswer(dto.getSampleAnswer())
                .rubric(dto.getRubric())
                .build();
                
        return answerKeyRepository.save(answerKey);
    }
}
