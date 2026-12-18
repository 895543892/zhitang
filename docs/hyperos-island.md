# 知糖 · HyperOS 上岛（Super Island / Focus）

把最新血糖与趋势箭头显示在小米 **HyperOS 超级岛 / 焦点通知**。数据源与主界面一致：[`GlucoseUiSnapshot`](../Common/src/main/java/com/zkcarl/zhitang/data/GlucoseUiSnapshot.kt)（mmol 一位小数 / mg/dL 整数 + `ExchangeTrend` 箭头）。

## HyperBridge 是什么

[HyperBridge v0.6.0](https://github.com/D4vidDf/HyperBridge/releases/tag/v0_6_0) **不是** 小米官方 Island SDK，也不是 LSPosed 模块（默认无需 Root）。

它是第三方 **通知桥**：

1. 用 **Notification Listener** 拦截其它 App 的状态栏通知；
2. 翻译成小米私有契约（`miui.focus.param` / `param_v2` JSON、`miui.focus.pics` 等）；
3. 由 HyperOS **SystemUI** 画成超级岛（HyperOS 4+）或焦点通知（HyperOS 3）。

可选能力：自定义翻译器（`.htrans`）、`RAW_PARAM_V2`、KWGT 风格微部件、国行 Live Update 引擎；国行部分机型可能还需 **Shizuku** 做系统 UI 旁路（见 HyperBridge 安装文档）。

知糖侧 **不依赖把 HyperBridge 编进 APK**；运行时由用户自行安装 HyperBridge，并把知糖加入其应用库。

## 知糖怎么接

| 路径 | 作用 |
| --- | --- |
| 专用静默通知 `hyperos_island` | 标题 `数值 箭头`，正文单位；独立 notification id，**不改** 主血糖通知 / 警报 / 悬浮窗 / 手环推送 |
| `miui.focus.param` extras | 尽力直写 Focus 契约；部分 Global/EEA ROM 可直接上岛 |
| `assets/hyperos/zhitang_glucose.htrans` | 给 HyperBridge 导入的翻译器；按 channel + extras 解析血糖 |

开关默认 **关**。失败只取消本通道通知并打日志，不影响其它表面。

## 用户怎么开

1. **系统**：小米 / Redmi / POCO，**HyperOS 3.0 或 4.0**（Android 15+ 常见）。国行若 HyperBridge 向导提示旁路，按官方文档配置 Shizuku/Sui。
2. **安装 HyperBridge**：[Play 商店](https://play.google.com/store/apps/details?id=com.d4viddf.hyperbridge) 或 [GitHub Release v0.6.0](https://github.com/D4vidDf/HyperBridge/releases/tag/v0_6_0)（`HyperBridge_v_0_6.apk`）。完成通知权限、通知读取、自启动与电池无限制等向导步骤。
3. **知糖**：设置 → 显示 → **通知显示** → 打开 **上岛（HyperOS）**。
4. **HyperBridge**：在应用库中启用 **知糖**；导入仓库内 `Common/src/mobile/assets/hyperos/zhitang_glucose.htrans`（或同目录 `translator.json`）。
5. 有新读数后，状态栏附近应出现紧凑胶囊（如 `6.0 →`）。若只出现普通通知、不上岛：检查 HyperBridge 是否在跑、知糖是否在白名单、通知渠道「上岛（HyperOS）」是否未关。

与「悬浮窗 → 动态孤岛模式」无关：后者是知糖自己的 overlay 贴挖孔，不是系统超级岛。

## 限制

- 非 HyperOS / 未装 HyperBridge：开关可开，但通常只有一条静默通知。
- 系统对第三方 `miui.focus.param` 可能忽略；可靠路径是 HyperBridge 桥接。
- 岛位有限，通话 / 导航等会抢占。
- LSPosed **不是** 本功能依赖；仅当你为其它模块需要时自行安装。

## 产物路径

| 产物 | 路径 |
| --- | --- |
| 推送实现 | `Common/src/mobile/java/com/zkcarl/zhitang/hyperos/` |
| 翻译器 | `Common/src/mobile/assets/hyperos/zhitang_glucose.htrans` |
| 本文档 | `docs/hyperos-island.md` |
| 本地 Release APK（示例） | `Common/build/outputs/apk/fullRelease/Common-full-release.apk`（以实际 flavor 为准） |
