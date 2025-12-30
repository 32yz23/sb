package com.device.strategy;

import com.device.model.Device;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 策略模式 - 按类型搜索
 */
public class SearchByType implements SearchStrategy {
    @Override
    public List<Device> search(List<Device> devices, String keyword) {
        return devices.stream()
                .filter(d -> d.getType().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
