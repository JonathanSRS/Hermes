package com.srs.hermes.resources.impl;

import com.srs.hermes.resources.JsonRequest;
import com.srs.hermes.resources.JsonResource;
import com.srs.hermes.services.impl.GerarIdServiceImpl;
import com.srs.hermes.services.impl.JsonProducerServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/json")
public class JsonResouceImpl implements JsonResource {

    private final JsonProducerServiceImpl jsonProducerServiceImpl;
    private final GerarIdServiceImpl gerarIdService;

    @Override
    @PostMapping
    public ResponseEntity<?> model(@RequestBody JsonRequest request) {

        var model = gerarIdService.gerarID(request);
        jsonProducerServiceImpl.sendJson(model);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
