package com.srs.consumer_hermes.listeners;

import com.srs.consumer_hermes.custom.StrinConsumerCustomListener;
import lombok.extern.log4j.Log4j2;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class StrConsumerListener {

    @KafkaListener(groupId = "group-0", topicPartitions = {
            @TopicPartition(topic = "str-topic", partitions = {"1"})
    }, containerFactory = "strContainerFactory")
    public void create(String message){
        log.info("CREATE ::: Receive message {}", message);
    }

    @KafkaListener(groupId = "group-1", topics = "str-topic", containerFactory = "validMessageContainerFactory")
    public void log(String message){
        log.info("LOG ::: Receive message {}", message);
    }

    @StrinConsumerCustomListener(groupId = "group-2")
    public void history(String message){
        log.info("HISTORY ::: Receive message {}", message);
    }
}
