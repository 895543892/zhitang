# 签名证书

`aiot-toolkit` 构建 debug / release RPK 时读取：

```
sign/debug/private.pem
sign/debug/certificate.pem
sign/release/private.pem   # 仅 npm run release
sign/release/certificate.pem
```

## 与手机 APK 对齐（互联必需）

xms-wearable 会校验 **APK 签名指纹 == RPK 证书指纹**。请从手机正式 keystore 导出 PEM：

```powershell
powershell -File scripts/sync-sign-from-keystore.ps1
```

会读取仓库根目录 `local.properties` 里的 `thekey*`，写入本目录 `debug/*.pem`（已被 `.gitignore`）。

仅本地随便试 UI、不接互联时，可用 OpenSSL 自签：

```bash
openssl req -newkey rsa:2048 -nodes -keyout debug/private.pem -x509 -days 3650 -out debug/certificate.pem -subj "/CN=zhitang-band-debug"
```

**不要**把含私钥的 pem 提交进公开仓库。
