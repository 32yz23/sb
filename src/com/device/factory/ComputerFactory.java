package com.device.factory;

import com.device.model.Computer;
import com.device.model.Device;

/**
 * 工厂模式 - 计算机工厂
 */
public class ComputerFactory implements DeviceFactory {
    @Override
    public Device createDevice(String id, String name, double price, String... params) {
        String cpu = params.length > 0 ? params[0] : "Intel i5";
        String memory = params.length > 1 ? params[1] : "8GB";
        return new Computer(id, name, price, cpu, memory);
    }
}
