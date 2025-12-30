@echo off
echo ═══════════════════════════════════════════════════════════════
echo     上传截图到GitHub
echo ═══════════════════════════════════════════════════════════════
echo.
echo 请确保你已经将截图保存到 screenshots 文件夹中：
echo   1. main-interface.png
echo   2. add-device.png
echo   3. decorate-device.png
echo   4. search-function.png
echo   5. log-panel.png
echo.
echo ═══════════════════════════════════════════════════════════════
pause
echo.
echo 正在添加文件到Git...
git add screenshots/
git add README.md
echo.
echo 正在提交...
git commit -m "添加运行效果截图"
echo.
echo 正在推送到GitHub...
git push
echo.
echo ═══════════════════════════════════════════════════════════════
echo 上传完成！
echo 访问查看：https://github.com/32yz23/sb
echo ═══════════════════════════════════════════════════════════════
pause
