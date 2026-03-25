package com.snapscan.core.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class ExamCreateDto {
    @NotNull(message = "Institution ID is required")
    private UUID institutionId;
    
    @NotBlank(message = "Exam name is required")
    private String name;
    
    @NotNull(message = "Exam date is required")
    @FutureOrPresent(message = "Exam date must be in the present or future")
    private LocalDateTime date;
}
