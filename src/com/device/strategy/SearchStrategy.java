package com.device.strategy;

import com.device.model.Device;
import java.util.List;

/**
 * 策略模式 - 搜索策略接口
 */
public interface SearchStrategy {
    List<Device> search(List<Device> devices, String keyword);
}
