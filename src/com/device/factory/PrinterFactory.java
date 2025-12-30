package com.device.factory;

import com.device.model.Device;
import com.device.model.Printer;

/**
 * 工厂模式 - 打印机工厂
 */
public class PrinterFactory implements DeviceFactory {
    @Override
    public Device createDevice(String id, String name, double price, String... params) {
        String printType = params.length > 0 ? params[0] : "激光";
        int speed = params.length > 1 ? Integer.parseInt(params[1]) : 30;
        return new Printer(id, name, price, printType, speed);
    }
}
