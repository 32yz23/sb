package com.device.decorator;

import com.device.model.Device;

/**
 * 装饰模式 - 设备装饰器基类
 */
public abstract class DeviceDecorator extends Device {
    protected Device device;

    public DeviceDecorator(Device device) {
        super(device.getId(), device.getName(), device.getPrice());
        this.device = device;
        this.status = device.getStatus();
    }

    @Override
    public String getType() {
        return device.getType();
    }
}
