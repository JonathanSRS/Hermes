package com.srs.hermes.resources;

import org.springframework.http.ResponseEntity;

public interface StringProducerResource {
    public ResponseEntity<?> sendMessage(String message);
}
