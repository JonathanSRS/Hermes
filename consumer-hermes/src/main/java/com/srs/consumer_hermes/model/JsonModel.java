package com.srs.consumer_hermes.model;

import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;

@ToString
@Getter
public class JsonModel implements Serializable {
    private long id;
    private String message;
}
