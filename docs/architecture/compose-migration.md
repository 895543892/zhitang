# Compose 迁移清单（本发不改屏幕）

原则见 `direction.md`：手表用自己的 Compose；电话上的旧 View 屏幕不强制整页移植。

## Category W（手表 / 已 Compose）

- Wear 主界面、校准、告警、最近读数等：保持现有 Compose，不回退 View。

## Category P（电话 — 仍以 View / 混用为主，本发不改）

| 入口 | 现状 | 判据（何时可删旧栈） |
| --- | --- | --- |
| 主页 Dashboard | Compose 为主 | 旧 View 残留确认无引用 |
| 历史浏览 | Compose | 同左 |
| 设置 ExpressiveSettings | Compose | 旧 PreferenceFragment 已无；JNI `openSettingsPanel` 在 Compose 激活时走 `PendingNavigation`→`settings`（1.2.95） |
| 传感器卡片 / 向导 | 混用 | `bluediag`/`MirrorSensors` 仍双轨；JNI 指血仪列表已改 Compose `settings/glucose-meters` |
| 校准列表 / BottomSheet | Compose | — |
| 浮动血糖 Overlay | 系统窗 + Compose | — |
| 旧 XML 布局残留 | 7 个 mobile layout 均有引用 | 已删无用 `Menus.java.bak`；无孤立 settings/dashboard XML |

- TalkBack / `Menus.show`：Compose 激活时 `openMenus` 直接返回并清 `menusOn`（1.2.96）；onCreate 在 `initComposeUI` 之后才恢复旧菜单

下一步（更大）：`bluediag`/`MirrorSensors` 归并 `SensorScreen` 后删 `bluesensor.xml`。
