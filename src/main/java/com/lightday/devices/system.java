package com.lightday.devices;

import java.io.File;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class system {
    private final ObjectMapper mapper = new ObjectMapper();

    // protocol data
    private String regname;
    private systemType type;

    // hardware
    public record SystemState(
            int cpuCores,
            long totalRam,
            long usedRam,
            long totalDisk,
            long usedDisk) {
        @Override
        public String toString() {
            return "{"
                    + "\"cpuCores\":" + cpuCores + ","
                    + "\"totalRam\":" + totalRam + ","
                    + "\"usedRam\":" + usedRam + ","
                    + "\"totalDisk\":" + totalDisk + ","
                    + "\"usedDisk\":" + usedDisk
                    + "}";
        }
    };

    // Network stuff
    private String hostname;
    private String ip;
    private short prefix;
    private String mask;
    private String broadcast;

    public system(String regName, systemType type) {
        this.regname = regName;
        this.type = type;
    }

    public void refreshDeviceInfo() throws Exception {
        InetAddress local = InetAddress.getLocalHost();
        NetworkInterface ni = NetworkInterface.getByInetAddress(local);
        this.hostname = local.getHostName();

        if (ni == null)
            throw new Exception("Network Interface unavailable");

        for (InterfaceAddress ia : ni.getInterfaceAddresses()) {
            if (!ia.getAddress().equals(local)) continue;

            this.hostname = local.getHostName();
            this.ip = ia.getAddress().getHostAddress();
            this.prefix = ia.getNetworkPrefixLength();

            int maskN = this.prefix == 0 ? 0 : 0xFFFFFFFF << (32 - this.prefix);
            this.mask = ((maskN >>> 24) & 0xFF) + "." +
                    ((maskN >>> 16) & 0xFF) + "." +
                    ((maskN >>> 8) & 0xFF) + "." +
                    (maskN & 0xFF);

            InetAddress broad = ia.getBroadcast();
            this.broadcast = broad != null ? broad.getHostAddress() : "";
        }
    }

    public String getRegname() {
        return regname;
    }

    public systemType getType() {
        return type;
    }

    public String getHostname() {
        return hostname;
    }

    public String getIp() {
        return ip;
    }

    public short getPrefix() {
        return prefix;
    }

    public String getMask() {
        return mask;
    }

    public String getBroadcast() {
        return broadcast;
    }

    public void setRegname(String regname) {
        this.regname = regname;
    }

    public void setType(systemType type) {
        this.type = type;
    }

    public SystemState getSystemState() {

        int cpuCores = 0;
        long totlRam = 0;
        long usedRam = 0;
        long totDisk = 0;
        long usedDisk = 0;

        OperatingSystemMXBean osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
        cpuCores = osBean.getAvailableProcessors();
        totlRam = osBean.getTotalMemorySize();
        usedRam = totlRam - osBean.getFreeMemorySize();

        File disk = new File(".").getAbsoluteFile();
        while (disk.getParentFile() != null) {
            disk = disk.getParentFile();
        }

        totDisk = disk.getTotalSpace();
        usedDisk = totDisk - disk.getFreeSpace();

        totlRam = totlRam / (1024L * 1024L);
        usedRam = usedRam / (1024L * 1024L);
        totDisk = totDisk / (1024L * 1024L * 1024L);
        usedDisk = usedDisk / (1024L * 1024L * 1024L);

        SystemState state = new SystemState(cpuCores, totlRam, usedRam, totDisk, usedDisk);

        return state;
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
