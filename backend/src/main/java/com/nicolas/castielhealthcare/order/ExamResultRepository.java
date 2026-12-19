package com.nicolas.castielhealthcare.order;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ExamResultRepository extends JpaRepository<ExamResult,Long>{
    boolean existsByExternalResultId(String externalResultId);
}