package com.lightday.devices;

public enum systemType {
    
    BLUEDOT("BD"),
    GOLDSTONE("GS"),
    VOYAGER("VG");
    
    private final String value;

    systemType(String value){
        this.value = value;
    }
    
    @Override 
    public String toString(){
        return value;
    }
}
