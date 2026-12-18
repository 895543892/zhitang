# 知糖 · HyperOS 上岛（内嵌）

最新血糖 + 趋势箭头显示在**超级岛**（挖孔附近居中胶囊）。**不必装 HyperBridge**。面向国行小米 / HyperOS，需要 Shizuku。

## 关键：StatusIcon ≠ 超级岛

| 位置 | 是什么 |
| --- | --- |
| 状态栏**左侧**「6.x →」小字 | 常驻通知 / StatusIcon，不是岛 |
| **居中**胶囊（图标 + 短文） | HyperOS 超级岛 |

## 上岛方式

和「小米超级岛发光版」同一条路：

1. 知糖自己用 `NotificationManager` 发出官方 Focus V3 通知（`miui.focus.param` + `miui.focus.pics`）
2. 首次上岛时，Shizuku 执行：
   - `cmd connectivity set-chain3-enabled true`
   - `cmd connectivity set-package-networking-enabled false com.xiaomi.xmsf`
3. 通知发出后等待 500ms，再恢复小米服务联网
4. 之后的血糖更新只刷新同一条通知，不再掐网

不混 AOSP `shortCriticalText` / `requestPromotedOngoing`，也不附加自定义 `RemoteViews`。超级岛不再放血糖曲线。

## 岛面

- 收起：左侧血糖读数，右侧箭头。不显示图标和单位
- 展开：官方 `iconTextInfo`。主数字是血糖，下一行单位，再下一行是趋势、范围和读数时间。右侧是应用图标
- 隐藏通知栏：`isShowNotification=false`

通道 id：`hyperos_island_v4`（`IMPORTANCE_HIGH`）。

## 请按这个开

1. 系统增强里授权 Shizuku
2. 知糖：设置 → 显示 → 通知显示 → **上岛** 打开
3. 点 **立即重试上岛**，期望状态以 `FOCUS ok` 开头
4. 看挖孔**居中**是否出现胶囊（不要只看左侧 StatusIcon）

## 代码

`Common/src/mobile/java/com/zkcarl/zhitang/hyperos/`
