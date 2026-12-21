package com.nicolas.castielhealthcare.config;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.*;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
@Configuration
public class RabbitConfig {
    public static final String EXCHANGE="castiel.events";
    public static final String QUEUE="exam.results";
    public static final String KEY="exam.result.received";
    @Bean AmqpAdmin amqpAdmin(ConnectionFactory cf){return new RabbitAdmin(cf);}
    @Bean TopicExchange exchange(){return new TopicExchange(EXCHANGE);}
    @Bean Queue queue(){return QueueBuilder.durable(QUEUE).build();}
    @Bean Binding binding(Queue q,TopicExchange e){return BindingBuilder.bind(q).to(e).with(KEY);}
}