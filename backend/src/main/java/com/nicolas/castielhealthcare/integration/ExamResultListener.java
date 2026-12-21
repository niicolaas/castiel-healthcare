package com.nicolas.castielhealthcare.integration;
import com.nicolas.castielhealthcare.config.RabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
public class ExamResultListener {
    @RabbitListener(queues=RabbitConfig.QUEUE)
    public void receive(String msg){System.out.println("Rabbit recebeu: "+msg);}
}