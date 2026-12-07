# 知糖（zhitang）

面向中文使用者的 Android CGM 客户端。当前主力场景是 Ottai 传感器与指尖血糖仪联动。

> **实验性软件，不是医疗器械。** 请勿单独作为给药或诊疗依据；重要读数请用官方系统核对。

## 身份

| 项 | 值 |
|---|---|
| 显示名 | 知糖 |
| `applicationId` | `com.zkcarl.zhitang` |
| Java / JNI 包 | `tk.glucodata`（native 符号绑定，不可改） |
| Gradle 工程名 | `Zhitang` |
| APK | `知糖-<version>.apk` |

## 构建

```bat
gradlew.bat :Common:assembleMobileRelease -PzhitangAbi=arm64-v8a
```

产物：`Common/build/outputs/apk/mobile/release/知糖-1.0.apk`

## 桌面悬浮窗

Windows 血糖悬浮窗在 `desktop-float/`：从 Nightscout 读取血糖曲线，支持置顶、托盘和游戏防误触。

```bat
cd desktop-float
启动.bat
```

详见 `desktop-float/README.md`。

## 说明

本仓库从 JugglucoNG 代码线独立出来，作为知糖产品线的主仓库。上游协议与 JNI 约定保持兼容；产品 UI、品牌与安装身份以本仓库为准。

详见 `docs/zhitang-1.0.md`。
