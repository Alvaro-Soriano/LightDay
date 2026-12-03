package com.lightday;



import com.lightday.classes.system;
import com.lightday.classes.system.SystemState;
import com.lightday.classes.systemType;


public class Main {
    public static void main(String[] args) throws Exception {
        system sys =  new system("test", systemType.BLUEDOT);
        sys.refreshDeviceInfo();

        SystemState state = sys.getSystemState();

        System.out.println(state);
    

    }
}


