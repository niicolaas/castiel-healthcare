package com.nicolas.castielhealthcare.order;

import jakarta.validation.constraints.NotBlank;

public record CreateExamOrderRequest (
    @NotBlank String externalOrderId,
    @NotBlank String examCode,
    @NotBlank String examName
) {}
