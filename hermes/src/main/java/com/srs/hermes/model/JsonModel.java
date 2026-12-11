package com.srs.hermes.model;

import lombok.Getter;

import java.io.Serializable;

@Getter
public class JsonModel implements Serializable {
    private long id;
    private String message;
}
