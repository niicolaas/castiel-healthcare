package com.nicolas.castielhealthcare.order;
import com.nicolas.castielhealthcare.config.RabbitConfig;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.net.URI;
import com.nicolas.castielhealthcare.integration.IntegrationLog;
import com.nicolas.castielhealthcare.integration.IntegrationLogRepository;
@RestController
public class ExamResultController {
    private final ExamOrderRepository orders;
    private final ExamResultRepository results;
    private final IntegrationLogRepository logs;
    private final RabbitTemplate rabbit;
    public ExamResultController(ExamOrderRepository orders,ExamResultRepository results, IntegrationLogRepository logs, RabbitTemplate rabbit) {
        this.orders=orders;this.results=results; this.logs=logs;this.rabbit=rabbit;
    }
    @PostMapping("/orders/{orderId}/results") @Transactional
    public ResponseEntity<ExamResultResponse> create(
            @PathVariable Long orderId,@Valid @RequestBody CreateExamResultRequest req){
        ExamOrder order=orders.findById(orderId).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));
        if(results.existsByExternalResultId(req.externalResultId()))
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Result already exists");
        ExamResult saved=results.save(new ExamResult(orderId,req.externalResultId(),req.resultValue(),req.unit()));
        logs.save(new IntegrationLog("ORU^R01",req.externalResultId(),"AA"));
        rabbit.convertAndSend(RabbitConfig.EXCHANGE,RabbitConfig.KEY,"result:"+saved.getId()+":order:"+orderId);
        order.markResulted();
        return ResponseEntity.created(URI.create("/orders/"+orderId+"/results/"+saved.getId()))
                .body(ExamResultResponse.from(saved));
    }
}