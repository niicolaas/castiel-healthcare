package com.nicolas.castielhealthcare.integration;
import jakarta.persistence.*;
import lombok.Getter;
import java.time.Instant;
@Entity @Getter @Table(name="integration_logs")
public class IntegrationLog {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="message_type",nullable=false) private String messageType;
    @Column(name="external_id",nullable=false) private String externalId;
    @Column(name="ack_code",nullable=false) private String ackCode;
    @Column(name="created_at",nullable=false,updatable=false) private Instant createdAt;
    protected IntegrationLog(){}
    public IntegrationLog(String messageType,String externalId,String ackCode){
        this.messageType=messageType;this.externalId=externalId;
        this.ackCode=ackCode;this.createdAt=Instant.now();
    }
}