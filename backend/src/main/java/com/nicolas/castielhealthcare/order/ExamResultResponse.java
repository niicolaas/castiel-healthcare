package com.nicolas.castielhealthcare.order;
import java.time.Instant;
public record ExamResultResponse(Long id,Long orderId,String externalResultId,
                                 String resultValue,String unit,Instant resultedAt){
    static ExamResultResponse from(ExamResult r){
        return new ExamResultResponse(r.getId(),r.getOrderId(),r.getExternalResultId(),
                r.getResultValue(),r.getUnit(),r.getResultedAt());
    }
}