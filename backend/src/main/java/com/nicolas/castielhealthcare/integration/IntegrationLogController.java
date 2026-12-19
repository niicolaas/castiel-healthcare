package com.nicolas.castielhealthcare.integration;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
public class IntegrationLogController {
    private final IntegrationLogRepository repository;
    public IntegrationLogController(IntegrationLogRepository repository){this.repository=repository;}
    @GetMapping("/integration-logs")
    public List<IntegrationLogResponse> list(){
        return repository.findAll().stream().map(IntegrationLogResponse::from).toList();
    }
}