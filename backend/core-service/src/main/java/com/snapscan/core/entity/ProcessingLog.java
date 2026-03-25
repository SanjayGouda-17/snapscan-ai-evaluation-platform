package com.snapscan.core.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "processing_logs", indexes = {
    @Index(name = "idx_log_job", columnList = "job_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProcessingLog {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private EvaluationJob job;
    
    @Column(length = 100)
    private String step;
    
    @Column(name = "log_message", columnDefinition = "TEXT")
    private String logMessage;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
