package com.srs.hermes.resources;

import com.srs.hermes.model.JsonModel;
import org.springframework.http.ResponseEntity;

public interface JsonResource {
    public ResponseEntity<JsonModel> model(JsonModel model);
}
