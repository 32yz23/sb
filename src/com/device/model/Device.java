package com.device.model;

/**
 * 设备基类
 */
public abstract class Device {
    protected String id;
    protected String name;
    protected String status;
    protected double price;

    public Device(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.status = "正常";
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
    public void setStatus(String status) { this.status = status; }

    public abstract String getType();
    public abstract String getDescription();
}
