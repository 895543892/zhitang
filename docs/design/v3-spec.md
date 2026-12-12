# 知糖 Design V3 — 玻璃质感（plan of record）

> 唯一事实源。改规格只改本文件；实现按分期推进。V2 Atelier 保持不变。

## 目标

iOS 级别的高级质感：允许华丽（假玻璃、弹簧、分组 inset），但不许廉价；任何一屏不满意可整屏回退到 V2。

## 挂载点

- `enum class AppStyle { V1, V2, V3 }`（`DesignV2.kt`）
- `LocalAppStyle` + `ZhitangTheme(appStyle=…)`
- 默认 **`AppStyle.V2`**；设置里提供 V2 / V3 开关（prefs: `app_style`）
- **不许覆盖** `AppTokensV2` / `TypographyV2` / `ShapesV2` / `MotionV2` / `ExpressiveMotion` 的 V2 语义值

## 硬约束

- 不改：BLE、告警评估、Room schema、Manifest、签名、网络层
- 不改首页六格结构与顺序；动效只能包裹
- 不新增依赖（Lottie / Haze / 图标库）除非任务点名；图标继续 `Symbols`
- 不引入运行时字体下载；仅 Inter + Noto Sans SC
- `prefersReducedMotion()` 为真时：退化为淡入或无动画
- 性能：单屏无限动画 ≤ 1；模糊层 ≤ 2；draw 阶段不 `new`；掉帧 = 未完成
- 中文不许负字距；tracking 只用于英文 caption

## 材质（假玻璃，非 backdrop blur）

Compose `Modifier.blur` 只糊自身，不做真背景模糊。V3 使用：

1. **页面底** `#0B0D11`（暗）/ `#F6F7F9`（亮）
2. **玻璃层** 8–14% 白填充 + 1dp 顶部高光 + 三停渐变模拟噪声模糊
3. **内容层** 实色 / 字

真 backdrop blur（RenderEffect / haze）另开评估，不进 P0–P2。

## 可量化语言

| 项 | 值 |
|----|----|
| 圆角 | 控件 12 / 卡片 20 / Sheet 32 / 胶囊 full（第五种禁止） |
| 间距 | 基准 4；gutter 20；分组 32；卡内 16 |
| 字号 | 44 / 34 / 28 / 22 / 17 / 15 / 13 / 11 |
| 色 | 1 强调色 + 3 状态色；状态色只上数值与图表 |
| 弹簧 | `dampingRatio 0.78–0.86`，`stiffness 260–420` |
| 按压 | scale 0.96 + Confirm 触感 |
| Sheet | 底部 0.94→1.0 + dim |
| 数字 | 400ms 交叉淡化，不做滚动计数 |

## 分期

1. **P0 骨架**（完成）：`AppStyle.V3` + `AppTokensV3` / `ShapesV3` / `MotionV3` / `TypographyV3`；底部 Tab 栏与 AppTopBar。验收：切 V2/V3 不崩、无布局跳动。
2. **P1 外壳**（完成）：设置首页 inset 分组（flush 中缝 + 内缩分隔线 + `v3GroupedCellColor`）；`StableModalBottomSheet` / `SingleChoiceDialog` V3 填充与 32 圆角；`paperReveal` / `softPress` 在 V3 走 `MotionV3` 且尊重 reduced-motion。
3. **P2 动效**（完成主路径）：设置行 `softPress` + Confirm；血糖数字 400ms 交叉淡化；导航页进退 V3 淡入+0.98 弹簧；均尊重 reduced-motion。Sheet 拖拽速度曲线依赖 M3 内部 AnchoredDraggable，暂不改框架，记入后续评估。
4. **P3 图表与仪表盘**（主路径完成，随 1.2.64 发布）：拆屏完成；hero（竖/横）+ 读数卡 + home-metrics 六格瓦片外围假玻璃；图表 `v3ChartFrostOverlay` 顶底轻雾。六格 tile **顺序未改**。设置「外观」搜索行需带 `route`/`action`（1.2.63 起已修，无目标 searchable 行不再进索引）。
5. **真 backdrop blur**（1.2.65）：Sheet / 单选对话框走 `Window.setBackgroundBlurRadius`（API 31+，`rememberV3WindowBackdropBlur`）；更低不支持时回退半透明填充。同窗滚动底栏/顶栏仍用 `v3GlassChrome` 假霜（无新增依赖）。延后：Sheet 拖拽速度曲线（M3 AnchoredDraggable 未开放）。

## 每轮工作法

- 一次只改一个 surface；先 5 行计划等确认再写代码
- 结束交付：改动清单 / 验收步骤 / 性能自检（动画数、模糊层、每帧分配）
- 只借鉴 iOS 的层级、留白、动效节奏，不复制具体控件
- 动效挂在叶子组件，避免 1Hz 读数重启父级动画

## 反噬坑

- 假玻璃观感够、成本低；真玻璃另议
- 首页 1Hz 读数：动效勿挂在随读数重组的父级
- SF Pro 有版权；用 Inter 的字重对比 + tabular figures + Noto SC
