package com.srs.hermes.services.impl;

import com.srs.hermes.services.StringProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class StringProducerServiceImpl implements StringProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Override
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
