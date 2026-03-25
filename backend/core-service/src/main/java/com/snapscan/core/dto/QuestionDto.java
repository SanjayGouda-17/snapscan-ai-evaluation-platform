package com.snapscan.core.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class QuestionDto {
    @NotNull(message = "Exam ID is required")
    private UUID examId;
    
    @NotBlank(message = "Question content is required")
    private String content;
    
    @NotNull(message = "Max marks are required")
    @Min(value = 1, message = "Max marks must be at least 1")
    private Integer maxMarks;
}
