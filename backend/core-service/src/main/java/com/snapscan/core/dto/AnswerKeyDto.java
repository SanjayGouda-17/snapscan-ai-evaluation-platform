package com.snapscan.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.Map;
import java.util.UUID;

@Data
public class AnswerKeyDto {
    @NotNull(message = "Question ID is required")
    private UUID questionId;
    
    @NotBlank(message = "Sample answer is required")
    private String sampleAnswer;
    
    @NotNull(message = "Rubric is required")
    private Map<String, Object> rubric;
}
