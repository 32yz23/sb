@echo off
echo 正在编译设备管理系统...
cd src
javac -encoding UTF-8 com/device/*.java com/device/*/*.java
if %errorlevel% == 0 (
    echo 编译成功！
) else (
    echo 编译失败！
    pause
    exit /b 1
)
pause
