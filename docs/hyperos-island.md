# 知糖 · HyperOS 上岛（内嵌）

最新血糖 + 趋势箭头显示在超级岛。**不必装 HyperBridge**。

## 国行为什么之前会失败

1. **官方 `miui.focus.param` 要小米鉴权**（APP_ID / 签名 / 企业开通）。未开通时，即使 `canShowFocus=true`，SystemUI 也会**忽略** Focus extras，通知只出现在通知栏。  
2. **旧通道 `IMPORTANCE_LOW`** 不利于被系统提升为岛。  
3. **XMSF 旁路恢复太快**（应保持约 1s，与 HyperBridge 一致）。  
4. HyperOS **4** 实测：不走小米鉴权时，岛吃的是 AOSP **promoted ongoing** 的 `smallIcon` + `shortCriticalText`。

## 现在的路径

| 模式 | 条件 | 行为 |
| --- | --- | --- |
| `SHIZUKU_BYPASS` | 国行 + Shizuku 已授权 | 短暂掐 `com.xiaomi.xmsf` 网络 → cancel+notify（带 Focus extras + shortCriticalText） |
| `AOSP_PROMOTED` | 小米 + API 36+ | 发 ongoing + `android.shortCriticalText`（HyperOS 4 岛上显示该短文） |
| `DIRECT_FOCUS` | 非国行且 `canShowFocus` | 直写 `miui.focus.param` |
| `NOTIFICATION_ONLY` | 其它 | 静默通知 |

通道 id：`hyperos_island_v2`（`IMPORTANCE_DEFAULT`）。

## 国行请按这个开

1. 知糖：设置 → 显示 → 通知显示 → **上岛** 打开。  
2. **系统**：设置 → 通知与控制中心 → 知糖 → 允许通知，并打开 **焦点通知 / 实时活动**（名称因 HyperOS 版本略有差异）。  
3. **Shizuku**：设置 → 系统增强 → 安装/启动并授权知糖（国行强烈建议）。  
4. 回到上岛页点 **立即重试上岛**，看 Toast 里的 `mode=` / `gate=` 诊断。  
5. 岛上文案应为短文本如 `6.0 →`（mmol 一位 / mgdl 整数）。

## 限制

- 未向小米申请 Focus APP_ID 时，大岛/小岛精细模板（`param_v2` 图文）在国行可能仍被忽略；HyperOS 4 摘要态靠 `shortCriticalText`。  
- 通话/导航等会抢岛位。  
- 失败不影响悬浮窗、主血糖通知、手环推送。

## 代码

`Common/src/mobile/java/com/zkcarl/zhitang/hyperos/`
