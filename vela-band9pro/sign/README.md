# 签名证书

`aiot-toolkit` 构建 debug / release RPK 时读取：

```
sign/debug/private.pem
sign/debug/certificate.pem
sign/release/private.pem   # 仅 npm run release
sign/release/certificate.pem
```

生成示例（OpenSSL）：

```bash
openssl req -newkey rsa:2048 -nodes -keyout debug/private.pem -x509 -days 3650 -out debug/certificate.pem -subj "/CN=zhitang-band-debug"
```

**不要**把含私钥的 pem 提交进公开仓库。侧载调试用 debug 证书即可。
