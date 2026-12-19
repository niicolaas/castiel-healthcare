package com.nicolas.castielhealthcare.order;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.net.URI;
@RestController
public class ExamResultController {
    private final ExamOrderRepository orders;
    private final ExamResultRepository results;
    public ExamResultController(ExamOrderRepository orders,ExamResultRepository results){
        this.orders=orders;this.results=results;
    }
    @PostMapping("/orders/{orderId}/results") @Transactional
    public ResponseEntity<ExamResultResponse> create(
            @PathVariable Long orderId,@Valid @RequestBody CreateExamResultRequest req){
        ExamOrder order=orders.findById(orderId).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));
        if(results.existsByExternalResultId(req.externalResultId()))
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Result already exists");
        ExamResult saved=results.save(new ExamResult(orderId,req.externalResultId(),req.resultValue(),req.unit()));
        order.markResulted();
        return ResponseEntity.created(URI.create("/orders/"+orderId+"/results/"+saved.getId()))
                .body(ExamResultResponse.from(saved));
    }
}