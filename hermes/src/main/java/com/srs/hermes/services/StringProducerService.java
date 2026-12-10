package com.srs.hermes.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class StringProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessage(String message){
        log.info("Send message {}", message);
        kafkaTemplate.send("str-topic", message);
//                .whenComplete(
//                (result, ex)->{
//                    if (ex == null){
//                        log.info("Send message with sucess {}", message);
//                        log.info("Partiotion {}, Offeser {}",
//                                result.getRecordMetadata().partition(),
//                                result.getRecordMetadata().offset());
//                    } else {
//                        log.error("Error send message");
//                    }
//                }
//        );
    }
}
