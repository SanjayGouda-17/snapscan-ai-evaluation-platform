package com.snapscan.core.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "evaluation_jobs", indexes = {
    @Index(name = "idx_job_sub", columnList = "submission_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EvaluationJob {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "submission_id", nullable = false, unique = true)
    private Submission submission;
    
    @Column(length = 50)
    private String status;
    
    @Column(name = "started_at")
    private LocalDateTime startedAt;
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
}
