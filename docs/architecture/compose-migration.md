# Compose 迁移清单（本发不改屏幕）

原则见 `direction.md`：手表用自己的 Compose；电话上的旧 View 屏幕不强制整页移植。

## Category W（手表 / 已 Compose）

- Wear 主界面、校准、告警、最近读数等：保持现有 Compose，不回退 View。

## Category P（电话 — 仍以 View / 混用为主，本发不改）

| 入口 | 现状 | 判据（何时可删旧栈） |
| --- | --- | --- |
| 主页 Dashboard | Compose 为主 | 旧 View 残留确认无引用 |
| 历史浏览 | Compose | 同左 |
| 设置 ExpressiveSettings | Compose | 旧 PreferenceFragment 无入口 |
| 传感器卡片 / 向导 | 混用 | 原生桥接稳定且无双写 |
| 校准列表 / BottomSheet | Compose | — |
| 浮动血糖 Overlay | 系统窗 + Compose | — |
| 旧 XML 布局残留 | 审计中 | 无 `setContentView` 引用后删除 |

本清单只记账；屏幕迁移另开任务，不与驱动/安全改动同发。
