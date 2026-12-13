package com.srs.hermes.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class JsonModel implements Serializable {
    private final UUID idempotencyKey;
    private final Long id;
    private final String message;

}
