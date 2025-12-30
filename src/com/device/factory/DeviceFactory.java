package com.device.factory;

import com.device.model.*;

/**
 * 工厂模式 - 设备工厂接口
 */
public interface DeviceFactory {
    Device createDevice(String id, String name, double price, String... params);
}
