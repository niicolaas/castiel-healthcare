package com.nicolas.castielhealthcare.order;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamOrderRepository extends JpaRepository<ExamOrder,Long> {
    boolean existsByExternalOrderId(String externalOrderId);
}
