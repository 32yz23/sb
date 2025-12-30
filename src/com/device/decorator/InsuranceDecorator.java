package com.device.decorator;

import com.device.model.Device;

/**
 * 装饰模式 - 保险装饰器
 */
public class InsuranceDecorator extends DeviceDecorator {
    private String insuranceType;

    public InsuranceDecorator(Device device, String insuranceType) {
        super(device);
        this.insuranceType = insuranceType;
    }

    @Override
    public String getDescription() {
        return device.getDescription() + String.format(" | 保险: %s", insuranceType);
    }

    @Override
    public double getPrice() {
        return device.getPrice() + 500;
    }
}
