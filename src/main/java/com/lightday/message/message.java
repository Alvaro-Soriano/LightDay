package com.lightday.message;

import java.time.Instant;
import java.time.LocalDateTime;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class message {
    private final ObjectMapper mapper = new ObjectMapper();
    
    private final messageType type;
    private final Instant timestamp;
    String message = "";

    public message(messageType type,String message) {
        this.type = type;
        this.timestamp = Instant.now();
        this.message = message;
    }

    public messageType getType() {
        return type;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

     public String toJson() throws JsonProcessingException {
        return mapper.writeValueAsString(this);
    }

    @Override
    public String toString() {
        try {
            return toJson();
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error generando JSON", e);
        }
    }


}
