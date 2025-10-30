package com.ldp.producer_service.services;

import com.ldp.producer_service.configs.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class StringService {

    private final RabbitTemplate rabbitTemplate;

    public void produce(String message){
        log.info("Received message: " + message);
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXG_NAME_MARKETPLACE,
                RabbitMQConfig.RK_PRODUCT_LOG,
                message
        );
    }
}
