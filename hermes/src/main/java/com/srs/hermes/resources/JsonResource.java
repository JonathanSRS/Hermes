package com.srs.hermes.resources;

import org.springframework.http.ResponseEntity;

public interface JsonResource {
    public ResponseEntity<?> model(JsonRequest request);
}
