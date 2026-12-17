# 知糖 · 小米手环 9 Pro（Vela 快应用 / RPK + Lua 主页表盘）

面向 **小米手环 9 Pro**（336×480，Xiaomi **Vela / HyperOS**）的血糖展示：

1. **快应用 `.rpk`**：大号血糖 + 箭头 + 迷你曲线；并把读数写成 `cgm.txt`
2. **Lua 主页表盘 `.face`**：抬腕主页直接看数值与近 4h 点阵（读上述文件）

手机端知糖 APK 经 **xms-wearable interconnect** 推送（见 `protocol.js`）：新读数、心跳、回前台、运动健康重连、手环 `sync` 请求都会 `sendMessage` + 近 4h 历史。

## 静默推送（默认不弹窗）

| 结论 | 说明 |
|---|---|
| **不能真正后台常驻收消息** | 官方 [Background Running](https://iot.mi.com/vela/quickapp/en/guide/framework/other/background-running.html) 白名单只有 `system.audio` / `system.request` / `system.geolocation`，**不含** `system.interconnect` |
| **无静默启动 API** | 手机侧只有 `launchWearApp`，会把「知糖」拉到前台（WatchDrip / band10-cgm 同款副作用） |
| **社区印证** | CGMBand FAQ：9 Pro 仅前台可收；Gadgetbridge/band10-cgm 每条读数都要 launch |

因此本仓库策略：

1. **默认只 `sendMessage`，不 `launchWearApp`**（设置 → 手表 → **推送时打开手环应用** 默认关）
2. RPK 在 `app.onCreate` / 页面 `onShow` 发 `{type:"sync"}`；手机监听后补推（用户手动打开「知糖」即可刷新 `cgm.txt`）
3. 需要「每次新读数都自动落盘、可短暂弹窗」时，再打开上述开关

### 验证（真机）

1. 装本目录 `dist/*.debug.*.rpk` + `watchface/dist/zhitang-cgm.face`，手机开「推送到小米手环」，**关闭**「推送时打开手环应用」。
2. 新血糖到达：手环**不应**弹出「知糖」；若 RPK 已退出，表盘可能暂不更新。
3. 上手环打开「知糖」：应触发 sync → 手机推送 → UI / `cgm.txt` 更新；回表盘约 10s 内看到新值。
4. 打开「推送时打开手环应用」：新读数会短暂拉起 RPK（与旧行为一致），表盘可持续自动刷新。

## 显示精度

- **mmol/L**：手环 UI 与 `cgm.txt` 的 `val` / `delta` 均为 **两位小数**（如 `7.20`；由 mg/dL÷18 后 `toFixed(2)`）
- **mg/dL**：仍为整数

## 现状

| 项 | 说明 |
|---|---|
| 快应用 | 血糖 + 趋势 + 近期迷你柱；等待手机时提示 |
| 主页表盘 | [`watchface/`](watchface/)：band10-cgm 同款「RPK 写文件 / Lua 读文件」 |
| 手机推送 | 设置 → 手表 → **推送到小米手环**；可选 **推送时打开手环应用** |
| 签名 | **APK 与 RPK 同一套证书**；`scripts/sync-sign-from-keystore.ps1` |
| 侧载 | **AstroBox**：先装 RPK，再装 `watchface/dist/zhitang-cgm.face` |

调研细节与其它方案对比见 [`watchface/README.md`](watchface/README.md)。

## 构建手环 RPK

```bash
cd vela-band9pro
powershell -File scripts/sync-sign-from-keystore.ps1
npm install
npm run build
```

产物：`vela-band9pro/dist/com.zkcarl.zhitang.debug.0.1.5.rpk`

## 构建主页表盘

```bash
cd vela-band9pro/watchface
python tools/pack_face.py
# → dist/zhitang-cgm.face
```

## 安装（主页可见血糖）

1. AstroBox 连接 9 Pro（AuthKey / 账号；手环「连接新手机」；建议强停小米运动健康）。
2. 安装 **快应用** `dist/*.debug.*.rpk`。
3. 安装 **表盘** `watchface/dist/zhitang-cgm.face`。
4. 手环选中「知糖CGM」表盘；手机打开「推送到小米手环」。
5. 默认不弹窗：打开手环「知糖」一次以 sync 写 `cgm.txt`；或打开「推送时打开手环应用」让每次推送自动写盘。

仅用快应用、不装表盘时：把「知糖」置顶到应用列表第一位亦可快速查看。

## 与手机的通信约定

见 `src/common/protocol.js`。摘要：

- 通道：`system.interconnect`（经小米运动健康）
- RPK `package` = `com.zkcarl.zhitang`
- 推送 JSON 含 `mgdl` / `unit` / `trend` / `ts` / `pts` / 可选 `ptimes` / `lo` / `hi`；过长时附加 `glucose_hist` 分片由 RPK 合并
- 手环上行：`{type:"sync"}` 请求补推
- 落盘：`storage`（UI）+ `internal://files/cgm.txt`（表盘，见 `facedata.js` / `FACE_DATA.md`）

## 能否绕过「小米运动健康」蓝牙直传？

**不能。** 知糖 → 9 Pro RPK 没有可用的「自建 GATT / 写特征值」路径。

| 路径 | 结论 |
|---|---|
| 知糖 APK 直连 BLE → RPK | ❌ RPK 侧官方 `system.bluetooth.ble` 在 **手环 9 / 9 Pro 不支持**；也无 `fetch`/`request` |
| 官方 `xms-wearable` interconnect | ✅ 唯一官方通道；`connectedNodes` / 授权 / `sendMessage` 都走已配对的 **小米运动健康** 进程 |
| AstroBox | 仅侧载 `.rpk`/`.face`；独占 GATT 时装包用，**不传血糖**，且与运动健康抢连 |
| Gadgetbridge `SEND_WATCH_APP_MESSAGE` | ⚠️ 社区用私有 protobuf（RPK cmd 20）**替代**运动健康当主机（Band 10 有先例）；与运动健康互斥，不是「知糖直写特征值」 |
| 假天气 / 仅通知 | 降级替代：无完整曲线；本仓库主路径不做假天气 |

因此日常推送必须：**运动健康保持连接 + 知糖 xms-wearable**。侧载时再临时强停运动健康给 AstroBox。

## 参考

- band10-cgm：https://codeberg.org/ChrisB85/band10-cgm
- CGMBand（9 Pro 快应用先例）：https://github.com/fengcunhan/CGMBand
- m0tral Lua 表盘示例：https://github.com/m0tral/MiWatchLuaWatchfaces
- AstroBox：https://astrobox.online/ · https://github.com/AstralSightStudios/AstroBox-NG
- Vela interconnect：https://iot.mi.com/vela/quickapp/en/features/network/interconnect.html
- Vela background：https://iot.mi.com/vela/quickapp/en/guide/framework/other/background-running.html
