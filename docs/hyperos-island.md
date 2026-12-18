# 知糖 · HyperOS 上岛（内嵌，无需 HyperBridge）

把最新血糖与趋势箭头显示在小米 **HyperOS 超级岛 / 焦点通知**。能力已内嵌知糖，**不必再装 HyperBridge**。数据源与主界面一致：[`GlucoseUiSnapshot`](../Common/src/main/java/com/zkcarl/zhitang/data/GlucoseUiSnapshot.kt)（mmol 一位小数 / mg/dL 整数 + `ExchangeTrend` 箭头）。

## 原理（继承自 HyperBridge / 官方契约）

小米官方岛通知就是：普通 `Notification` + extras `miui.focus.param`（`param_v2` JSON）。见[小米开发者文档](https://dev.mi.com/xiaomihyperos/documentation/detail?pId=2131)。

HyperBridge 做的是「拦截别人的通知再自己发一条带 Focus extras 的通知」。知糖只发自己的血糖，因此直接走同一条写岛路径，不再依赖第二款 App。

国行 HyperOS 常对第三方包做焦点白名单。HyperBridge 的做法是：Shizuku 短暂掐断 `com.xiaomi.xmsf`（MiPush）网络，让校验失败，再 `notify` 带 `miui.focus.param` 的通知。知糖用同一旁路（[`HyperOsIslandCnBypass`](../Common/src/mobile/java/com/zkcarl/zhitang/hyperos/HyperOsIslandCnBypass.kt)），仍只需授权已有的 Shizuku，不装 HyperBridge。

## 降级链

| 模式 | 条件 | 行为 |
| --- | --- | --- |
| `DIRECT_FOCUS` | HyperOS 3+ 且 `canShowFocus` | 直接 `notify` + `miui.focus.param` |
| `SHIZUKU_BYPASS` | 支持岛但无白名单，且 Shizuku 已授权 | XMSF 旁路后 `notify` |
| `NOTIFICATION_ONLY` | 非 HyperOS / 无岛能力 / 国行且无 Shizuku | 静默常驻通知（含 Focus extras，以备日后放行） |

探测项（均 try-catch）：`notification_focus_protocol`、`persist.sys.feature.island`、`content://miui.statusbar.notification.public` 的 `canShowFocus`、Shizuku 就绪。

## 用户怎么开

1. **系统**：小米 / Redmi / POCO，**HyperOS 3.0 或 4.0**。
2. **知糖**：设置 → 显示 → **通知显示** → 打开 **上岛（HyperOS）**。
3. **国行若不上岛**：设置 → **系统增强（Shizuku）** → 安装/启动 Shizuku 并授权知糖 → 再开一次上岛。  
   Shizuku 是无线调试特权服务，不是第二个「岛」App；读数与其它功能从不依赖它。
4. **不必**安装 HyperBridge、LSPosed、HyperIsland 模块（那些是可选社区方案，本功能不要求）。

与「悬浮窗 → 动态孤岛模式」无关：后者是知糖 overlay 贴挖孔。

## 限制

- 非 HyperOS：开关可开，通常只有静默通知。
- 国行白名单 + 未授权 Shizuku：无法强制上岛（与 HyperBridge 相同物理限制）。
- 岛位有限，通话 / 导航等会抢占。
- 失败只影响本通道 notification id，不影响悬浮窗、主血糖通知、警报、手环推送。

## 产物路径

| 产物 | 路径 |
| --- | --- |
| 能力探测 / 旁路 / 推送 | `Common/src/mobile/java/com/zkcarl/zhitang/hyperos/` |
| 本文档 | `docs/hyperos-island.md` |
| 本地 Release APK（示例） | `Common/build/outputs/apk/mobile/release/zhitang-*.apk` |

可选遗留：`assets/hyperos/zhitang_glucose.htrans` 仅在你仍想用 HyperBridge 时导入；**默认路径不再需要**。
