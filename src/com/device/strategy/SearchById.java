package com.device.strategy;

import com.device.model.Device;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 策略模式 - 按ID搜索
 */
public class SearchById implements SearchStrategy {
    @Override
    public List<Device> search(List<Device> devices, String keyword) {
        return devices.stream()
                .filter(d -> d.getId().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}
