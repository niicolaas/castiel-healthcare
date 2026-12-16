package com.nicolas.castielhealthcare.patient;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByExternalId(String externalId);
}