package com.nicolas.castielhealthcare.order;
import jakarta.persistence.*;
import lombok.Getter;
import java.time.Instant;
@Entity @Getter @Table(name="exam_results")
public class ExamResult {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="order_id",nullable=false) private Long orderId;
    @Column(name="external_result_id",nullable=false,unique=true) private String externalResultId;
    @Column(name="result_value",nullable=false) private String resultValue;
    private String unit;
    @Column(name="resulted_at",nullable=false,updatable=false) private Instant resultedAt;
    protected ExamResult(){}
    public ExamResult(Long orderId,String externalResultId,String resultValue,String unit){
        this.orderId=orderId;this.externalResultId=externalResultId;
        this.resultValue=resultValue;this.unit=unit;this.resultedAt=Instant.now();
    }
}