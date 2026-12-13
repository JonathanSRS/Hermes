package com.srs.consumer_hermes.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.UUID;

@ToString
@Getter
public class JsonModel implements Serializable {
    private final UUID idempotencyKey;
    private final Long id;
    private final String message;

    @JsonCreator
    public JsonModel(
            @JsonProperty("idempotencyKey") UUID idempotencyKey,
            @JsonProperty("id") Long id,
            @JsonProperty("message") String message) {

        this.idempotencyKey = idempotencyKey;
        this.id = id;
        this.message = message;
    }
}
