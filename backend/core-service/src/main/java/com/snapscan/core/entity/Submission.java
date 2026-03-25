package com.snapscan.core.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;
import java.util.List;

@Entity
@Table(name = "submissions", indexes = {
    @Index(name = "idx_sub_exam", columnList = "exam_id"),
    @Index(name = "idx_sub_student", columnList = "student_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Submission {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private User student;
    
    @Column(name = "document_url", length = 512)
    private String documentUrl;
    
    @Column(nullable = false, length = 50)
    private String status;

    @OneToMany(mappedBy = "submission", cascade = CascadeType.ALL)
    private List<Evaluation> evaluations;
}
