# 知糖（zhitang）

面向中文使用者的 Android CGM 客户端。当前主力场景是 Ottai 传感器与指尖血糖仪联动。

> **实验性软件，不是医疗器械。** 请勿单独作为给药或诊疗依据；重要读数请用官方系统核对。

## 身份

| 项 | 值 |
|---|---|
| 显示名 | 知糖 |
| `applicationId` | `com.zkcarl.zhitang` |
| Java / JNI 包 | `com.zkcarl.zhitang` |
| Gradle 工程名 | `Zhitang` |
| APK | `知糖-<version>.apk` |

独立产品：不与 Juggluco / xDrip+ 的私有广播协议互通。实时分享请用知糖广播或 Nightscout。

## 构建

正式签名（本机有 `Common/everyone.keystore` 或传入 `-Pthekey*`）：

```bat
gradlew.bat :Common:assembleMobileRelease -PzhitangAbi=arm64-v8a
```

新克隆若没有 keystore，release 配置会回退到 **debug 签名**，也可用：

```bat
gradlew.bat :Common:assembleMobileDebug -PzhitangAbi=arm64-v8a
```

生成本地开发用 keystore：

```bat
scripts\gen-dev-keystore.ps1
```

Linux / CI（ubuntu）：

```bash
scripts/gen-dev-keystore.sh
# 或一行：
# keytool -genkeypair -v -keystore Common/everyone.keystore -alias thealias -keyalg RSA -keysize 2048 -validity 10000 -storepass IDontKnow -keypass IDontKnow -dname 'CN=Zhitang Dev, OU=Dev, O=zkcarl, L=Local, ST=Local, C=CN'
```

产物：`Common/build/outputs/apk/mobile/release/知糖-<version>.apk`

## 本地 API（Web 服务）

设置中的 **知糖本地 API** 在本机提供 Pebble 风格血糖 HTTP 端点，供手表、小组件或自有客户端拉取读数；**不是** xDrip+ 或通用 Nightscout 互通。

| 建议 | 说明 |
|---|---|
| 默认「仅本地」 | 仅 `127.0.0.1` / 本机回环；最安全，适合同设备客户端。 |
| 局域网访问 | 关闭「仅本地」前请设置 **API 密钥**（URL 路径前缀）；未设密钥时应用会强制保持仅本地。 |
| HTTPS | 暴露到局域网或更广网络时优先开启 SSL；可自签或导入 `privkey.pem` / `fullchain.pem`。 |
| 明文 HTTP | 应用全局禁止随意明文（`network_security_config`）；仅 `localhost` / `127.0.0.1` 等显式例外。Nightscout / 外发 URL 请用 **HTTPS**；`http://` 局域网地址将无法连接。 |

## 桌面悬浮窗

见 `desktop-float/README.md`。

## 说明

详见 `docs/zhitang-1.0.md`、`docs/zhitang-1.1.md`。

`.gitattributes` 已声明 `tools/alert-sounds/**/*.wav` 走 LFS；WAV 已迁入 Git LFS（含 acoustic-study 子目录）。新克隆需安装 git-lfs 并 `git lfs pull`。

```bash
git lfs migrate import --include="tools/alert-sounds/**/*.wav"
```
