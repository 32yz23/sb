package com.device.model;

/**
 * 服务器设备
 */
public class Server extends Device {
    private int cores;
    private String storage;

    public Server(String id, String name, double price, int cores, String storage) {
        super(id, name, price);
        this.cores = cores;
        this.storage = storage;
    }

    @Override
    public String getType() {
        return "服务器";
    }

    @Override
    public String getDescription() {
        return String.format("核心数: %d, 存储: %s", cores, storage);
    }

    public int getCores() { return cores; }
    public String getStorage() { return storage; }
}
