package com.srs.hermes.services.impl;

import com.srs.hermes.model.JsonModel;
import com.srs.hermes.resources.JsonRequest;
import com.srs.hermes.services.GerarIdService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GerarIdServiceImpl implements GerarIdService {

    @Override
    public JsonModel gerarID(JsonRequest payload) {
        return new JsonModel(UUID.randomUUID(), payload.id(), payload.message());
    }
}
