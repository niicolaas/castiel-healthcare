package com.nicolas.castielhealthcare.order;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;

@RestController
public class ExamOrderController {

    private final ExamOrderRepository repository;

    public ExamOrderController(ExamOrderRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/patients/{patientId}/orders")
    public ResponseEntity<ExamOrderResponse> create(
            @PathVariable Long patientId,
            @Valid @RequestBody CreateExamOrderRequest request) {
        if (repository.existsByExternalOrderId(request.externalOrderId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Order with externalOrderId " + request.externalOrderId() + " already exists");
        }
        ExamOrder saved = repository.save(new ExamOrder(
                patientId, request.externalOrderId(), request.examCode(), request.examName()
        ));
        return ResponseEntity
                .created(URI.create("/orders/" + saved.getId()))
                .body(ExamOrderResponse.from(saved));
    }

    @GetMapping("/orders/{id}")
    public ExamOrderResponse findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ExamOrderResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Order with id " + id + " not found"));
    }
}