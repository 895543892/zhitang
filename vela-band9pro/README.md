# 知糖 · 小米手环 9 Pro（Vela 快应用 / RPK + Lua 主页表盘）

面向 **小米手环 9 Pro**（336×480，Xiaomi **Vela / HyperOS**）的血糖展示：

1. **快应用 `.rpk`**：大号血糖 + 箭头 + 迷你曲线；并把读数写成 `cgm.txt`
2. **Lua 主页表盘 `.face`**：抬腕主页直接看数值与近 4h 点阵（读上述文件）

手机端知糖 APK 经 **xms-wearable interconnect** 推送（见 `protocol.js`），每次新读数会 `launchWearApp`，以便后台无法常驻的 RPK 能落盘。

## 现状

| 项 | 说明 |
|---|---|
| 快应用 | 血糖 + 趋势 + 近期迷你柱；等待手机时提示 |
| 主页表盘 | [`watchface/`](watchface/)：band10-cgm 同款「RPK 写文件 / Lua 读文件」 |
| 手机推送 | 设置 → 手表 → **推送到小米手环**；附带近 4h `pts` |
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

产物：`vela-band9pro/dist/com.zkcarl.zhitang.debug.0.1.3.rpk`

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
5. 新血糖到达后，手环会短暂打开「知糖」写文件，回到表盘即可看到更新。

仅用快应用、不装表盘时：把「知糖」置顶到应用列表第一位亦可快速查看。

## 与手机的通信约定

见 `src/common/protocol.js`。摘要：

- 通道：`system.interconnect`（经小米运动健康）
- RPK `package` = `com.zkcarl.zhitang`
- 推送 JSON 含 `mgdl` / `unit` / `trend` / `ts` / `pts` / `lo` / `hi`
- 落盘：`storage`（UI）+ `internal://files/cgm.txt`（表盘，见 `facedata.js` / `FACE_DATA.md`）

## 参考

- band10-cgm：https://codeberg.org/ChrisB85/band10-cgm
- CGMBand（9 Pro 快应用先例）：https://github.com/fengcunhan/CGMBand
- m0tral Lua 表盘示例：https://github.com/m0tral/MiWatchLuaWatchfaces
- AstroBox：https://astrobox.online/ · https://github.com/AstralSightStudios/AstroBox-NG
- Vela interconnect：https://iot.mi.com/vela/quickapp/en/features/network/interconnect.html
