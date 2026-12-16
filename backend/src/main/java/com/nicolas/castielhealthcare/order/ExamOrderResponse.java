package com.nicolas.castielhealthcare.order;

import java.time.Instant;

public record ExamOrderResponse (
        Long id,
        Long patientId,
        String externalOrderId,
        String examCode,
        String examName,
        ExamOrder.OrderStatus status,
        Instant createdAt
) {
    static ExamOrderResponse from(ExamOrder examOrder) {
        return new ExamOrderResponse(
                examOrder.getId(),
                examOrder.getPatientId(),
                examOrder.getExternalOrderId(),
                examOrder.getExamCode(),
                examOrder.getExamName(),
                examOrder.getStatus(),
                examOrder.getCreatedAt()
        );
    }
}