# 知糖 · 小米手环 9 Pro 主页血糖表盘

## 调研结论（别人怎么把血糖弄上表盘）

| 方案 | 9 Pro 可行？ | 机制 | 主页？曲线？ |
|---|---|---|---|
| **band10-cgm**（ChrisB85） | **采用此路线**（同 OS 族） | 快应用写 `cgm.txt` → **Lua 表盘**每 ~10s `io.open` 读 | ✅ 主页 + 曲线 |
| **WatchDrip+**（8 Pro / 9 / 10） | ❌ 作者明确不支持 9 Pro（「简化版」、Mi Fitness Mod 无 WatchDrip 表盘） | 改版 Mi Fitness 装 Watchdrip+ Lua 面 + 手机 SDK 唤醒快应用写 `info.json` | 仅非 Pro |
| **CGMBand** | 仅快应用 | interconnect → RPK UI；FAQ 写「表盘做不到」——**未走共享文件** | 上滑应用，非主页 |
| **Mi8WfBinTool + wfDef dataSrc** | 静态壳可以 | 二进制表盘只绑系统字段（时间/心率/天气…），**无第三方血糖 dataSrc** | ❌ 动态血糖 |
| **Gadgetbridge / Juggluco 假天气** | 理论有限 | 把血糖塞进天气温度/图标 | 无完整曲线；9 Pro GB 支持度未知 |
| **AstroBox 侧载** | ✅ 安装通道 | 装 `.rpk` / `.face` / `.bin`，本身不传血糖 | — |

**我们采用：CGMBand/知糖已有 interconnect 推送 + band10-cgm 的「RPK 写文件 / Lua 表盘读文件」。**  
手机 `sendMessage` → RPK 写 `internal://files/cgm.txt` → 主页 Lua 表盘读  
`/data/quickapp/files/com.zkcarl.zhitang/cgm.txt`。  
默认**不** `launchWearApp`（避免每次弹「知糖」）；需要自动落盘时再开手机设置「推送时打开手环应用」。详见上级 [README · 静默推送](../README.md)。

参考源码：

- https://codeberg.org/ChrisB85/band10-cgm （`FACE_DATA.md` / `facedata.js` / `cgm_data.lua`）
- https://github.com/m0tral/MiWatchLuaWatchfaces （9 Pro Lua 示例）
- WatchDrip 博客：9 Pro **不受支持**（[原文评论](https://bigdigital.home.blog/2024/11/28/xiaomi-89-support/)）

## 产物路径

| 产物 | 路径 |
|---|---|
| 快应用（写 cgm.txt） | `../dist/com.zkcarl.zhitang.debug.0.1.5.rpk` |
| Lua 表盘包 | `dist/zhitang-cgm.face`（本目录 `python tools/pack_face.py`） |
| EasyFace 工程 | `easyface/`（用 EasyFace / 米坛工具打开 `ZhitangCgm.fprj`） |
| 数据契约 | `FACE_DATA.md` |

完整示例：

```
C:\Users\Carl\Desktop\zhitang\vela-band9pro\dist\com.zkcarl.zhitang.debug.0.1.5.rpk
C:\Users\Carl\Desktop\zhitang\vela-band9pro\watchface\dist\zhitang-cgm.face
```

## 构建表盘

```bash
cd vela-band9pro/watchface
python tools/test_cgm_data.py
pip install pillow   # 预览图可选
python tools/pack_face.py
# → dist/zhitang-cgm.face
```

若 `.face` 在某固件上安装失败，改用 **EasyFace** 打开 `easyface/ZhitangCgm.fprj`，目标机型选手环 9 Pro，再导出官方兼容包。

## AstroBox 安装（主页可见）

1. 手环已在「小米运动健康」配对；记下 AuthKey（或 AstroBox 账号同步）。
2. 手环：设置 → **连接新手机**；建议强停「小米运动健康」避免 GATT 抢连。
3. **先装快应用**：队列 → 资源类型 **快应用** → `../dist/*.debug.*.rpk`。
4. **再装表盘**：设备页 → **表盘** → `+` → `watchface/dist/zhitang-cgm.face`（类型选表盘）。
5. 退出配对，让手环连回小米运动健康；长按表盘选「知糖CGM …」。
6. 手机知糖：设置 → 手表 → **推送到小米手环** 打开；「推送时打开手环应用」默认关。
7. 打开手环「知糖」一次（sync 写盘），或打开 launch 开关让每次推送自动写盘；回主页约 10s 应看到数值 / 曲线。

## 能力与限制

| 项 | 说明 |
|---|---|
| 主页可见 | ✅ Lua 表盘 |
| 曲线 | ✅ 近 4h 抽稀点（手机 `pts`）；非医疗级连续 CGM 图 |
| 精度 | mmol **两位小数**（`val`/`delta`）；mg/dL 整数 |
| 刷新 | 手机推送；默认不 launch；表盘约 **10s** 读一次文件 |
| 副作用 | 仅当打开「推送时打开手环应用」时才会短暂弹「知糖」 |
| 签名 | APK 与 RPK 必须同证书（见上级 README） |
| 风险 | 自定义 Lua 表盘属非官方 API；出错可能表盘异常，可用充电座快拔恢复 / 恢复出厂（见社区文档） |
| 不做 | 假天气骗 dataSrc；WatchDrip+（9 Pro 无官方适配） |

## 目录

```
watchface/
  FACE_DATA.md          # cgm.txt 契约
  lua/                  # 表盘源码（pack_face 输入）
  easyface/             # EasyFace 工程副本
  samples/cgm.txt       # 样例数据
  tools/pack_face.py    # → dist/zhitang-cgm.face
  tools/test_cgm_data.py
  dist/                 # 构建产物（gitignore 可选提交）
```
