package com.device.model;

/**
 * 打印机设备
 */
public class Printer extends Device {
    private String printType;
    private int speed;

    public Printer(String id, String name, double price, String printType, int speed) {
        super(id, name, price);
        this.printType = printType;
        this.speed = speed;
    }

    @Override
    public String getType() {
        return "打印机";
    }

    @Override
    public String getDescription() {
        return String.format("类型: %s, 速度: %d页/分钟", printType, speed);
    }

    public String getPrintType() { return printType; }
    public int getSpeed() { return speed; }
}
