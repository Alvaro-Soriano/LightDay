package com.lightday.devices;

public enum systemType {
    
    BLUEDOT("BD"),
    GOLDSTONE("GS"),
    VOYAGER("VG");
    
    private final String valor;

    systemType(String Valor){
        this.valor = Valor;
    }

    @Override 
    public String toString(){
        return valor;
    }
}
