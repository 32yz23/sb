package com.device.singleton;

import com.device.model.Device;
import com.device.observer.DeviceObserver;
import java.util.*;

/**
 * 单例模式 - 设备管理器
 */
public class DeviceManager {
    private static DeviceManager instance;
    private List<Device> devices;
    private List<DeviceObserver> observers;

    private DeviceManager() {
        devices = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public static synchronized DeviceManager getInstance() {
        if (instance == null) {
            instance = new DeviceManager();
        }
        return instance;
    }

    public void addDevice(Device device) {
        devices.add(device);
        notifyObservers("添加设备: " + device.getName());
    }

    public void removeDevice(Device device) {
        devices.remove(device);
        notifyObservers("删除设备: " + device.getName());
    }

    public void updateDevice(Device device) {
        notifyObservers("更新设备: " + device.getName());
    }

    public List<Device> getAllDevices() {
        return new ArrayList<>(devices);
    }

    public Device getDeviceById(String id) {
        return devices.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 观察者模式相关方法
    public void addObserver(DeviceObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(DeviceObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (DeviceObserver observer : observers) {
            observer.update(message);
        }
    }
}
