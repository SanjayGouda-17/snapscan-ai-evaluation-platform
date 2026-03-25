package com.snapscan.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class SubmissionCreateDto {
    @NotNull(message = "Exam ID is required")
    private UUID examId;
    
    @NotNull(message = "Student ID is required")
    private UUID studentId;
    
    @NotBlank(message = "Document URL is required")
    private String documentUrl;
}
