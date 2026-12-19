package com.nicolas.castielhealthcare.integration;
import java.time.Instant;
public record IntegrationLogResponse(Long id,String messageType,String externalId,String ackCode,Instant createdAt){
    static IntegrationLogResponse from(IntegrationLog l){
        return new IntegrationLogResponse(l.getId(),l.getMessageType(),l.getExternalId(),l.getAckCode(),l.getCreatedAt());
    }
}