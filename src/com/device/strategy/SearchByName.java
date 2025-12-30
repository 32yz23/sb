package com.device.strategy;

import com.device.model.Device;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 策略模式 - 按名称搜索
 */
public class SearchByName implements SearchStrategy {
    @Override
    public List<Device> search(List<Device> devices, String keyword) {
        return devices.stream()
                .filter(d -> d.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
