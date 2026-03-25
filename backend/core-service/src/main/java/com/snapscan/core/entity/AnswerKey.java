package com.snapscan.core.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import lombok.*;
import java.util.UUID;
import java.util.Map;

@Entity
@Table(name = "answer_keys", indexes = {
    @Index(name = "idx_answerkey_question", columnList = "question_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AnswerKey {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false, unique = true)
    private Question question;
    
    @Column(name = "sample_answer", nullable = false, columnDefinition = "TEXT")
    private String sampleAnswer;
    
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> rubric;
}
