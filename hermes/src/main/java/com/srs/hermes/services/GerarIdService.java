package com.srs.hermes.services;

import com.srs.hermes.model.JsonModel;
import com.srs.hermes.resources.JsonRequest;

public interface GerarIdService {
    JsonModel gerarID(JsonRequest payload);
}
