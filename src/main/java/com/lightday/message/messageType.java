package com.lightday.message;

public enum messageType {
    ERROR("E"),
    MESSAGE("M"),
    WARNING("W"),
    BROADCAST("B"),
    FILEREF("F");

    private final String value;
    messageType(String value){
        this.value = value;
    }
    
    @Override 
    public String toString(){
        return value;
    }

}
