package com.device.factory;

import com.device.model.Device;
import com.device.model.Server;

/**
 * 工厂模式 - 服务器工厂
 */
public class ServerFactory implements DeviceFactory {
    @Override
    public Device createDevice(String id, String name, double price, String... params) {
        int cores = params.length > 0 ? Integer.parseInt(params[0]) : 8;
        String storage = params.length > 1 ? params[1] : "1TB";
        return new Server(id, name, price, cores, storage);
    }
}
