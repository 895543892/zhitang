# 知糖 · 小米手环 9 Pro（Vela 快应用 / RPK）

面向 **小米手环 9 Pro**（336×480，Xiaomi **Vela / HyperOS** 穿戴运行时，**不是** Zepp OS）的最小血糖展示快应用。

产物是 `.rpk`（Vela JS 快应用包，与手机快应用同属 RPK 形态，但跑在手表/手环 Vela 上）。

## 现状

| 项 | 说明 |
|---|---|
| 本目录 | 可构建的 UI 骨架：大号血糖 + 趋势箭头 + `interconnect` 收包约定 |
| 手机推送 | **尚未**接入知糖 APK；装上后先显示 demo 读数，等手机端 xms-wearable 联调 |
| 本机构建 | 需要 Node.js ≥ 18 + `aiot-toolkit`；当前开发机若无 Node，请先安装再 `npm run build` |
| 侧载 | 用 **AstroBox**（首选）或米坛「表盘自定义工具」安装 `dist/*.debug.*.rpk` |

## 构建

```bash
cd vela-band9pro
npm install
# 首次会自动生成 debug 签名（也可用 npm run cert:debug；见 sign/README.md）
npm run build
```

产物：`vela-band9pro/dist/com.zkcarl.zhitang.debug.0.1.0.rpk`  
（完整路径示例：`C:\Users\…\zhitang\vela-band9pro\dist\com.zkcarl.zhitang.debug.0.1.0.rpk`）

零售固件侧载一般只认 **debug** 包；`npm run release` 自签包常被拒。

## 安装到 9 Pro

1. 手环已在「小米运动健康」完成官方配对。
2. 打开 [AstroBox](https://astrobox.online/)（或 AstroBox-NG），小米账号同步 / 填 AuthKey。
3. 手环：设置 → 系统/我的设备 → **连接新手机**；装包前建议强停「小米运动健康」避免 GATT 抢连。
4. AstroBox → 安装应用 → 本地文件 → 选上述 `.rpk` → 一键安装。
5. 手环应用列表出现「知糖」。

备选侧载：表盘自定义工具、Notify for Xiaomi（社区方案，步骤因工具而异）。

## 与手机的通信约定

见 `src/common/protocol.js`。摘要：

- 通道：`system.interconnect`（经小米运动健康 / xms-wearable）
- RPK `package` 刻意设为 `com.zkcarl.zhitang`，与手机 `applicationId` 对齐，方便日后 interconnect
- 推送 JSON：`{ "type":"glucose", "v":1, "mgdl":120, "unit":"mmol", "trend":"Flat", "ts":... }`

**不做**整包知糖 APK 发版；手机 sidecar 联调另开任务。

## 替代路径（无需 RPK）

仓库已有：

- **Wear OS** 完整 flavor（`Common/src/wear`）
- 通知转发 / 前台血糖通知（手环可镜通知）
- **Gadgetbridge / Watchdrip+**（设置里旧 Mi Band / Amazfit 天气位方案；对 9 Pro Vela 生态支持有限，优先 RPK 或通知）

## 参考

- 官方 Vela JS：https://iot.mi.com/vela/quickapp/
- AstroBox：https://github.com/AstralSightStudios/AstroBox-NG · https://abox.run/
- 同类开源：bandpad、mi-band9-gaodenav、techpie_wear（结构可对照）
