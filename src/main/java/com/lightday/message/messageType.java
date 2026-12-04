package com.lightday.message;

public enum messageType {
    ERROR("e"),
    MESSAGE("m"),
    WARNING("w"),
    BROADCAST("B");

    private final String value;
    messageType(String value){
        this.value = value;
    }
    @Override 
    public String toString(){
        return value;
    }

}
