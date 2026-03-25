package com.snapscan.core.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.Map;

@Entity
@Table(name = "rubric_versions", indexes = {
    @Index(name = "idx_rubric_ak", columnList = "answer_key_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RubricVersion {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "answer_key_id", nullable = false)
    private AnswerKey answerKey;
    
    @Column(nullable = false)
    private Integer version;
    
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "rubric_data", nullable = false, columnDefinition = "jsonb")
    private Map<String, Object> rubricData;
    
    @Column(name = "effective_date", nullable = false)
    private LocalDateTime effectiveDate;
}
