# BLE 重连统一、AAPS 安全、血糖换算、AdaptiveV2、密钥

## 已完成摘要

- AAPS allowlist（1.2.86）；共用 BLE 重连唤醒（1.2.87–1.2.88）
- 血糖 ÷18 统一（1.2.89–1.2.90）
- AdaptiveV2：Estimate / Modes / State / ObservationCore / EstimatorCore+Profile（至 1.2.93）；LagEstimator 仍按驱动分叉（接口 `AdaptiveV2LagEstimatorApi`）
- `KeystoreStringCipher` + `SecurePreferenceStrings`
  - Outbound API token（1.2.91）
  - Nightscout follower secret、Ottai access/glucose secret、MQ auth token/password（1.2.92）
  - iCan 云 appSecret、AES 会话密钥（prefs）；SettingsExporter 排除 `icanhealth_cloud_app_secret` / `icanhealth_aes_key_*`
- `StatsViewModel` 构造注入；`compose-migration.md`

## 尚未做

- AdaptiveV2 LagEstimator 实现合并（语义/持久化不兼容，仅接口共享）
- BuildConfig 厂商 secret；`ican-cloud-creds.json` 明文文件
- Compose 屏幕迁移；kover 门槛上调
