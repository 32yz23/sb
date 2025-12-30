package com.device.decorator;

import com.device.model.Device;

/**
 * 装饰模式 - 保修装饰器
 */
public class WarrantyDecorator extends DeviceDecorator {
    private int warrantyYears;

    public WarrantyDecorator(Device device, int warrantyYears) {
        super(device);
        this.warrantyYears = warrantyYears;
    }

    @Override
    public String getDescription() {
        return device.getDescription() + String.format(" | 保修: %d年", warrantyYears);
    }

    @Override
    public double getPrice() {
        return device.getPrice() + (warrantyYears * 200);
    }
}
