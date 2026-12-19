package com.nicolas.castielhealthcare.order;
import jakarta.validation.constraints.NotBlank;
public record CreateExamResultRequest(
        @NotBlank String externalResultId,
        @NotBlank String resultValue,
        String unit) {}