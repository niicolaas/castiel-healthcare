package com.nicolas.castielhealthcare.order;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;


@Entity
@Getter
@Table(name = "exam_orders")
public class ExamOrder {

    public enum OrderStatus { REQUESTED, SENT, RESULTED, CANCELLED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "patient_id", nullable = false)
    private Long patientId;

    @Column(name = "external_order_id", nullable = false, unique = true)
    private String externalOrderId;

    @Column(name = "exam_code", nullable = false)
    private String examCode;

    @Column(name = "exam_name", nullable = false)
    private String examName;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OrderStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected ExamOrder() {}

    public ExamOrder(Long patientId, String externalOrderId, String examCode, String examName) {
        this.patientId = patientId;
        this.externalOrderId = externalOrderId;
        this.examCode = examCode;
        this.examName = examName;
        this.status = OrderStatus.REQUESTED;
        this.createdAt = Instant.now();
    }

    public void markResulted(){ this.status=OrderStatus.RESULTED; }
}
