# 电脑可视化预览

在这台 Windows 电脑上打开知糖界面，直接点、截图、对照改动。

## 一次启动

在仓库根目录执行：

```powershell
powershell -File tools\desktop-preview\Start-ZhitangPreview.ps1 -Capture
```

脚本会：

1. 启动名为 `zhitang_phone` 的 Android 35 模拟器
2. 如有需要，编译 `x86_64` 调试包
3. 安装 `com.zkcarl.zhitang.debug`
4. 授予预览所需权限，并切到中文界面
5. 给这台模拟器写入本机授权
6. 打开主界面，并把模拟器窗口放到桌面可见位置
7. 加上 `-Capture` 时，截首页、报表、传感器、设置，并打开预览页

截图和预览页在 `.local\desktop-preview\`。

## 只截当前画面

模拟器已经开着时：

```powershell
powershell -File tools\desktop-preview\Capture-ZhitangPreview.ps1
```

## 说明

- 这是调试包，只用于电脑上看界面。正式手机仍用发布包。
- 模拟器没有真实 CGM，首页会显示无传感器或空数据，这是正常的。
- 模拟器窗口保持打开，可以直接用鼠标点。
