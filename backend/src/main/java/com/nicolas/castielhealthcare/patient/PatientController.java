package com.nicolas.castielhealthcare.patient;

import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientRepository repository;

    public PatientController(PatientRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<PatientResponse> create(@Valid @RequestBody CreatePatientRequest request) {
        if (repository.existsByExternalId(request.externalId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Patient with externalId " + request.externalId() + " already exists");
        }
        Patient saved = repository.save(new Patient(
                request.externalId(), request.fullName(), request.birthDate(), request.gender()));
        return ResponseEntity
                .created(URI.create("/patients/" + saved.getId()))
                .body(PatientResponse.from(saved));
    }

    @GetMapping("/{id}")
    public PatientResponse findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(PatientResponse::from)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Patient " + id + " not found"));
    }
}