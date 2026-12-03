package com.lightday;



import com.lightday.devices.system;
import com.lightday.devices.systemType;
import com.lightday.devices.system.SystemState;


public class Main {
    public static void main(String[] args) throws Exception {
        system sys =  new system("test", systemType.BLUEDOT);
        sys.refreshDeviceInfo();

        SystemState state = sys.getSystemState();

        System.out.println(state);
    

    }
}


