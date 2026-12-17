# 知糖 · 小米手环 9 Pro（Vela 快应用 / RPK）

面向 **小米手环 9 Pro**（336×480，Xiaomi **Vela / HyperOS** 穿戴运行时，**不是** Zepp OS）的血糖展示快应用。

产物是 `.rpk`（Vela JS 快应用包）。手机端知糖 APK 经 **xms-wearable interconnect**（小米运动健康）按 `protocol.js` 推送最新读数与近期点。

## 现状

| 项 | 说明 |
|---|---|
| 本目录 | 大号血糖 + 趋势箭头 + **近期迷你曲线**；无缓存时显示「等待手机」 |
| 图标 | `src/common/logo.png`（192×192，与手机 `ic_launcher` 一致；manifest `icon` 已指向它） |
| 手机推送 | 知糖 APK（设置 → 手表 → **推送到小米手环**，默认开）经 `Common/libs/xms-wearable-lib_1.4_release.aar`；附带近 4h 抽稀点 `pts` |
| 签名对齐 | **APK 与 RPK 必须同一套证书**；用 `scripts/sync-sign-from-keystore.ps1` 从 `everyone.keystore` 导出 PEM 后再 `npm run build` |
| 侧载 | **AstroBox**（首选）或米坛「表盘自定义工具」安装 `dist/*.debug.*.rpk` |
| 表盘 | **不能**把第三方血糖画进系统表盘主页；见 [`watchface/README.md`](watchface/README.md) |

## 构建手环 RPK

```bash
cd vela-band9pro
# 与手机正式签名对齐（推荐，联调必需）
powershell -File scripts/sync-sign-from-keystore.ps1
npm install
npm run build
```

产物：`vela-band9pro/dist/com.zkcarl.zhitang.debug.0.1.2.rpk`  
完整路径示例：`C:\Users\Carl\Desktop\zhitang\vela-band9pro\dist\com.zkcarl.zhitang.debug.0.1.2.rpk`

便携 Node：`%LOCALAPPDATA%\nodejs-portable\node.exe`（把该目录加入 PATH 后再 `npm run build`）。

零售固件侧载一般只认 **debug** 包；`npm run release` 自签包常被拒。

## 构建手机端（含推送）

```bash
# 仓库根目录；需已有 Common/libs/xms-wearable-lib_1.4_release.aar（见 Common/libs/README.md）
.\gradlew.bat :Common:assembleMobileDebug
# 或正式签名：
.\gradlew.bat :Common:assembleMobileRelease
```

Debug APK 若用 Android 默认 debug 证书，则 RPK 也必须用同一 debug 证书签名，否则 interconnect 会 `fingerprint verify failed`。  
日常联调请：**正式签名 APK + sync-sign 后的 RPK**（都来自 `everyone.keystore`）。

## 安装到 9 Pro（快应用）

1. 手环已在「小米运动健康」完成官方配对。
2. 打开 [AstroBox](https://astrobox.online/)，小米账号同步 / 填 AuthKey。
3. 手环：设置 → 系统/我的设备 → **连接新手机**；装包前建议强停「小米运动健康」避免 GATT 抢连。
4. 若已装旧版「知糖」RPK（另一套证书），先**卸载**再装新包。
5. AstroBox → 安装应用 → 资源类型选 **快应用** → 本地文件 → 选上述 `.rpk` → 一键安装。
6. 手环应用列表出现「知糖」（应有水滴 launcher 图标）。
7. **建议置顶**：小米运动健康 → 设备 → 系统设置 → 应用顺序管理 → 把「知糖」拖到第一位（上滑一下即可打开，接近「主页可读」）。

## 表盘安装（AstroBox）

自定义 `.bin` 表盘步骤与能力边界见 [`watchface/README.md`](watchface/README.md)。  
**知糖血糖曲线不走表盘**，请安装本目录 RPK。

## 与手机的通信约定

见 `src/common/protocol.js`。摘要：

- 通道：`system.interconnect`（经小米运动健康 / xms-wearable）
- RPK `package` = `com.zkcarl.zhitang`（与手机 `applicationId` 一致）
- 推送 JSON：`{ "type":"glucose", "v":1, "mgdl":120, "unit":"mmol", "trend":"Flat", "arrow":"→", "ts":..., "pts":[95,98,...,120], "lo":70, "hi":180 }`
- `pts`：近约 4 小时、mg/dL 整数、从早到晚，最多 48 点（手环画迷你柱状曲线）
- 手机数据源：`GlucoseUiSnapshotStore` + `HistoryRepository.getDisplayHistory`

## 验证步骤

1. 手机安装含推送的知糖 APK；确认设置 → 手表 →「推送到小米手环」为开。
2. 手环安装本目录新构建的 `*.debug.0.1.2.rpk`（签名已与 APK 对齐）。
3. 小米运动健康保持连接；首次推送可能弹出设备授权（DEVICE_MANAGER），允许知糖。
4. 手机出新血糖后，打开手环「知糖」：应显示数值 + 箭头 + 上方曲线，不再是「等待手机」。
5. 若一直等待：看 logcat 标签 `XiaomiBandIC` / `XiaomiBandPush`（签名失败会明确提示）。

## 替代路径（无需 RPK）

- **Wear OS** flavor（`Common/src/wear`）
- 通知转发 / 前台血糖通知（手环可镜通知）
- **Gadgetbridge / Watchdrip+**（设置里旧方案；对 9 Pro Vela 支持有限）

## 参考

- 官方 Vela JS：https://iot.mi.com/vela/quickapp/
- interconnect：https://iot.mi.com/vela/quickapp/en/features/network/interconnect.html
- 图标规范：manifest `icon` 提供 **192×192** 正方形 PNG（勿自带圆角）
- AstroBox：https://github.com/AstralSightStudios/AstroBox-NG · https://abox.run/
- 表盘工具：https://github.com/zhy8388608/Mi8WfBinTool（9 Pro = `n67`）
- 同类开源：CGMBand、bandqq、mi-band9-gaodenav、MiNavigateRing
