package com.srs.hermes.resources.impl;

import com.srs.hermes.resources.StringProducerResource;
import com.srs.hermes.services.StringProducerService;
import com.srs.hermes.services.impl.StringProducerServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/producer")
public class StringProducerResourceImpl implements StringProducerResource {

    private final StringProducerServiceImpl producerService;

    @Override
    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody String message){
        producerService.sendMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
