package com.device.model;

/**
 * 计算机设备
 */
public class Computer extends Device {
    private String cpu;
    private String memory;

    public Computer(String id, String name, double price, String cpu, String memory) {
        super(id, name, price);
        this.cpu = cpu;
        this.memory = memory;
    }

    @Override
    public String getType() {
        return "计算机";
    }

    @Override
    public String getDescription() {
        return String.format("CPU: %s, 内存: %s", cpu, memory);
    }

    public String getCpu() { return cpu; }
    public String getMemory() { return memory; }
}
