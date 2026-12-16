package com.nicolas.castielhealthcare.patient;

import java.time.Instant;
import java.time.LocalDate;

public record PatientResponse(
        Long id,
        String externalId,
        String fullName,
        LocalDate birthDate,
        String gender,
        Instant createdAt
) {
    static PatientResponse from(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getExternalId(),
                patient.getFullName(),
                patient.getBirthDate(),
                patient.getGender(),
                patient.getCreatedAt()
        );
    }
}