package com.device.observer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 观察者模式 - 日志观察者
 */
public class LogObserver implements DeviceObserver {
    private StringBuilder logs;
    private static final DateTimeFormatter formatter = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public LogObserver() {
        logs = new StringBuilder();
    }

    @Override
    public void update(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logEntry = String.format("[%s] %s\n", timestamp, message);
        logs.append(logEntry);
        System.out.println(logEntry);
    }

    public String getLogs() {
        return logs.toString();
    }

    public void clearLogs() {
        logs.setLength(0);
    }
}
