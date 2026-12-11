package com.srs.hermes.services.impl;

import com.srs.hermes.model.JsonModel;
import com.srs.hermes.services.JsonProducerService;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.io.Serializable;

@Log4j2
@Service
public class JsonProducerServiceImpl implements JsonProducerService {
    @Autowired
    private KafkaTemplate<String, Serializable> kafkaTemplate;

    @SneakyThrows
    @Override
    public void sendJson(JsonModel jsonModel) {
        log.info("Json Recebido {}", jsonModel);
        kafkaTemplate.send("json-topic", jsonModel);
    }
}
