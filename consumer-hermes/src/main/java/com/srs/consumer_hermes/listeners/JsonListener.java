package com.srs.consumer_hermes.listeners;

import com.srs.consumer_hermes.model.JsonModel;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;


import static java.lang.Thread.sleep;

@Log4j2
@Component
public class JsonListener {

    @SneakyThrows
    @KafkaListener(topics = "json-topic", groupId = "create-group", containerFactory = "jsonContainerFactory")
    public void validJson(@Payload JsonModel model){
        log.info("Validando Json ....");
        sleep(2000);
        log.info("Json Valido ::: {}", model.toString());
    }
}
