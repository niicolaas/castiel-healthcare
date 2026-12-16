package com.nicolas.castielhealthcare.patient;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import java.time.LocalDate;

public record CreatePatientRequest(
        @NotBlank String externalId,
        @NotBlank String fullName,
        @NotNull @Past LocalDate birthDate,
        @NotBlank String gender
) {
}