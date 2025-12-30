# 设备管理系统 - 设计模式演示

[![Java](https://img.shields.io/badge/Java-8%2B-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![GitHub](https://img.shields.io/badge/GitHub-32yz23%2Fsb-green.svg)](https://github.com/32yz23/sb)

> 🚀 一个完整展示5种经典设计模式的Java桌面应用程序

## 📥 克隆项目

```bash
git clone https://github.com/32yz23/sb.git
```

## 项目简介
这是一个基于Java Swing的桌面设备管理系统，完整展示了5种经典设计模式的应用。

## 快速开始

### 克隆项目
```bash
git clone https://github.com/32yz23/sb.git
cd sb
```

### 编译运行
```bash
# Windows系统
compile.bat    # 编译
run.bat        # 运行

# 或者手动编译运行
cd src
javac -encoding UTF-8 com/device/*.java com/device/*/*.java
java com.device.Main
```

## 运行效果

### 主界面
![主界面](screenshots/main-interface.png)

### 添加设备（工厂模式）
![添加设备](screenshots/add-device.png)

### 装饰设备（装饰模式）
![装饰设备](screenshots/decorate-device.png)

### 搜索功能（策略模式）
![搜索功能](screenshots/search-function.png)

### 日志监控（观察者模式）
![日志监控](screenshots/log-panel.png)

## 设计模式应用

### 1. 工厂模式 (Factory Pattern)
- **位置**: `factory/` 包
- **实现**: `DeviceFactory` 接口及其实现类
- **作用**: 创建不同类型的设备对象（计算机、服务器、打印机）
- **优势**: 解耦对象创建逻辑，易于扩展新设备类型

### 2. 单例模式 (Singleton Pattern)
- **位置**: `singleton/DeviceManager.java`
- **实现**: 双重检查锁定的线程安全单例
- **作用**: 全局唯一的设备管理器，统一管理所有设备
- **优势**: 确保系统中只有一个设备管理实例

### 3. 装饰模式 (Decorator Pattern)
- **位置**: `decorator/` 包
- **实现**: `DeviceDecorator` 基类及装饰器（保修、保险）
- **作用**: 动态为设备添加额外功能和属性
- **优势**: 灵活组合功能，避免类爆炸

### 4. 策略模式 (Strategy Pattern)
- **位置**: `strategy/` 包
- **实现**: `SearchStrategy` 接口及搜索策略
- **作用**: 支持多种搜索方式（按名称、类型、ID）
- **优势**: 算法可互换，易于添加新搜索策略

### 5. 观察者模式 (Observer Pattern)
- **位置**: `observer/` 包
- **实现**: `DeviceObserver` 接口和 `LogObserver`
- **作用**: 实时记录系统操作日志
- **优势**: 松耦合的事件通知机制

## 系统功能

1. **设备管理**
   - 添加设备（使用工厂模式创建）
   - 删除设备
   - 查看设备列表

2. **设备装饰**
   - 添加保修服务
   - 添加保险服务
   - 动态计算价格

3. **智能搜索**
   - 按名称搜索
   - 按类型搜索
   - 按ID搜索
   - 策略可切换

4. **日志监控**
   - 实时显示操作日志
   - 时间戳记录
   - 日志清空功能

## 运行方法

### Windows系统
1. 编译项目：
   ```
   compile.bat
   ```

2. 运行程序：
   ```
   run.bat
   ```

### 手动编译运行
```bash
# 编译
cd src
javac -encoding UTF-8 com/device/*.java com/device/*/*.java

# 运行
java com.device.Main
```

## 技术栈
- Java SE 8+
- Swing GUI
- 面向对象设计
- 设计模式

## 界面特点
- 现代化扁平设计
- 蓝白配色方案
- 响应式布局
- 友好的用户交互
- 实时日志显示

## 项目结构
```
device-management-system/
├── src/
│   └── com/
│       └── device/
│           ├── Main.java              # 程序入口
│           ├── model/                 # 数据模型
│           │   ├── Device.java
│           │   ├── Computer.java
│           │   ├── Server.java
│           │   └── Printer.java
│           ├── factory/               # 工厂模式
│           │   ├── DeviceFactory.java
│           │   ├── ComputerFactory.java
│           │   ├── ServerFactory.java
│           │   └── PrinterFactory.java
│           ├── singleton/             # 单例模式
│           │   └── DeviceManager.java
│           ├── decorator/             # 装饰模式
│           │   ├── DeviceDecorator.java
│           │   ├── WarrantyDecorator.java
│           │   └── InsuranceDecorator.java
│           ├── strategy/              # 策略模式
│           │   ├── SearchStrategy.java
│           │   ├── SearchByName.java
│           │   ├── SearchByType.java
│           │   └── SearchById.java
│           ├── observer/              # 观察者模式
│           │   ├── DeviceObserver.java
│           │   └── LogObserver.java
│           └── ui/                    # 用户界面
│               └── MainFrame.java
├── compile.bat                        # 编译脚本
├── run.bat                           # 运行脚本
└── README.md                         # 项目说明
```

## 使用说明

1. **添加设备**: 点击"添加设备"按钮，选择设备类型，填写相关信息
2. **装饰设备**: 选中设备后点击"装饰设备"，可添加保修或保险服务
3. **搜索设备**: 选择搜索策略，输入关键词进行搜索
4. **删除设备**: 选中设备后点击"删除设备"
5. **查看日志**: 右侧面板实时显示所有操作记录

## 设计亮点

- ✅ 完整实现5种设计模式
- ✅ 代码结构清晰，职责分明
- ✅ 界面美观，用户体验良好
- ✅ 功能完整，逻辑严谨
- ✅ 易于扩展和维护

## 作者
设备管理系统 v1.0
